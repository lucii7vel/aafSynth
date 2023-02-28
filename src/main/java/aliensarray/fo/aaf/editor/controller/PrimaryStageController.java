package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.editor.app.AppContext;
import aliensarray.fo.aaf.editor.app.ImageGenerator;
import aliensarray.fo.aaf.editor.app.ImageResampler;
import aliensarray.fo.aaf.editor.app.StyleTheme;
import aliensarray.fo.aaf.editor.control.CharsetPane;
import aliensarray.fo.aaf.editor.control.ColorPalettePane;
import aliensarray.fo.aaf.editor.control.PointTranslator;
import aliensarray.fo.aaf.editor.data.ColorPalette;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.nio.charset.Charset;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.prefs.Preferences;

public class PrimaryStageController{

    private static final int DEFAULT_IMAGE_SCALE = 50;

    @FXML private Pane rootPane;

    @FXML private MenuController menuController;

    @FXML private ImageView imageView;

    private final DoubleProperty editAreaScaleProperty;
    @FXML private ScrollPane editAreaScrollPane;
    @FXML private HBox editAreaHBox;
    @FXML private VBox editAreaVBox;

    @FXML private HBox palettePlaceholder;

    @FXML private Pane primaryColorPresentation;
    @FXML private Pane secondaryColorPresentation;

    private ColorPalettePane colorPalettePane;

    @FXML private ComboBox<Charset> codePageSelector;
    @FXML private ScrollPane charsetPaneArea;
    @FXML private CharsetPane charsetPane;

    @FXML private SymbolDescOptionsController symbolDescOptionsController;

    private final ObjectProperty<WritableImage> editImageOriginal;
    private PointTranslator xTranslator;
    private PointTranslator yTranslator;

    public PrimaryStageController(){
        editAreaScaleProperty = new SimpleDoubleProperty(50d);
        editImageOriginal = new SimpleObjectProperty<>();
    }

    @FXML
    private void initialize(){

        String styleThemeName = Preferences.userRoot().node("AAF_SYNTH").get("STYLE_THEME", "Moonlight");
        StyleTheme styleTheme = StyleTheme.getAvailableStyles().stream()
                .filter(theme -> theme.getName().equals(styleThemeName))
                .findFirst()
                .orElse(StyleTheme.MOONLIGHT);

        rootPane.getStylesheets().add(styleTheme.getStyleCss());

        DefaultMenuActionsExecutor menuActionsExecutor = new DefaultMenuActionsExecutor(() -> (Stage)rootPane.getScene().getWindow());

        menuController.setMenuActionsExecutor(menuActionsExecutor);

        editAreaVBox.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null) editAreaHBox.setPrefSize(newVal.getWidth(), newVal.getHeight());
        });

        editAreaScrollPane.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null) editAreaVBox.setPrefSize(newVal.getWidth(), newVal.getHeight());
        });

        editAreaVBox.setOnScroll(scrollEvent -> {
            if(scrollEvent.isControlDown()){
                scrollEvent.consume();
                editAreaScaleProperty.setValue(editAreaScaleProperty.get() + (scrollEvent.getDeltaY()/scrollEvent.getMultiplierY())*5d);
                if(editAreaScaleProperty.get() > 0d)
                    imageView.setImage(ImageResampler.resample(editImageOriginal.get(), (float)editAreaScaleProperty.get()));
            }
        });

        BiConsumer<Pane, Color> colorPresent = (pane, color) ->
            pane.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));

        colorPalettePane = new ColorPalettePane(ColorPalette.getAvailableColors());
        colorPalettePane.colorProperty().addListener((obs, oldVal, newVal) -> colorPresent.accept(primaryColorPresentation, newVal));
        colorPalettePane.secondaryColorProperty().addListener((obs, oldVal, newVal) -> colorPresent.accept(secondaryColorPresentation, newVal));
        colorPresent.accept(primaryColorPresentation, colorPalettePane.colorProperty().get());
        colorPresent.accept(secondaryColorPresentation, colorPalettePane.secondaryColorProperty().get());
        palettePlaceholder.getChildren().add(colorPalettePane);

        codePageSelector.getItems().addAll(Charset.availableCharsets().values());
        codePageSelector.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null){
                charsetPaneArea.setVisible(true);
                charsetPane.charsetProperty().setValue(newVal);
            }else charsetPaneArea.setVisible(false);
        });

        imageView.imageProperty().addListener((obs, oldVal, newVal) ->
            Optional.ofNullable(editImageOriginal.get())
                    .ifPresent(origin -> {
                        xTranslator = new PointTranslator((int)newVal.getWidth(), (int)origin.getWidth());
                        yTranslator = new PointTranslator((int)newVal.getHeight(), (int)origin.getHeight());
                    })
        );

        editImageOriginal.addListener((obs, oldVal, newVal) -> {
            if(newVal != null){
                imageView.setImage(ImageResampler.resample(newVal, DEFAULT_IMAGE_SCALE));
            }
        });

        imageView.setOnMouseClicked(e -> {
            if(!e.getButton().equals(MouseButton.PRIMARY) && !e.getButton().equals(MouseButton.SECONDARY))
                return;
            Color drawColor = e.getButton().equals(MouseButton.PRIMARY) ? colorPalettePane.colorProperty().get()
                    : colorPalettePane.secondaryColorProperty().get();

            int x = xTranslator.trans((int)e.getX());
            int y = yTranslator.trans((int)e.getY());

            editImageOriginal.get().getPixelWriter().setColor(x, y, drawColor);
            imageView.setImage(ImageResampler.resample(editImageOriginal.get(), (float)editAreaScaleProperty.get()));
            AppContext.getEditingFile().getGlyphs().get(charsetPane.selectedItemProperty().get())
                    .update(x, y, (byte)ColorPalette.colorToNumb(drawColor));
        });

        charsetPane.selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null){
                editImageOriginal.set(
                        ImageGenerator.get(
                                AppContext.getEditingFile().getDescriptions().get(newVal),
                                AppContext.getEditingFile().getGlyphs().get(newVal)
                        ));

                Optional.ofNullable(AppContext.getEditingFile()).ifPresentOrElse(
                        file -> {
                            SymbolDescription desc = file.getDescriptions().get(newVal);
                            symbolDescOptionsController.widthProperty().set((int) desc.getWidth());
                            symbolDescOptionsController.heightProperty().set((int) desc.getHeight());
                            symbolDescOptionsController.disableControls(false);
                        },
                        () -> symbolDescOptionsController.disableControls(true))
                ;
            }
        });

    }

}
