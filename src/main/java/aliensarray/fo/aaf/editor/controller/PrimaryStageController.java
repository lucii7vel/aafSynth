package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.*;
import aliensarray.fo.aaf.editor.app.actions.ChangeAafFileGlyphPixelValue;
import aliensarray.fo.aaf.editor.app.actions.EditGlyphAction;
import aliensarray.fo.aaf.editor.app.actions.GlyphMergeAction;
import aliensarray.fo.aaf.editor.app.event.FileModificationEvent;
import aliensarray.fo.aaf.editor.app.event.GlyphUpdateEvent;
import aliensarray.fo.aaf.editor.control.CharsetPane;
import aliensarray.fo.aaf.editor.control.ColorPalettePane;
import aliensarray.fo.aaf.editor.data.ColorPalette;
import aliensarray.fo.aaf.editor.util.GlyphMerger;
import aliensarray.lucii7vel.listen2j.ReactionEngine;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import jfxtras.styles.jmetro.JMetro;
import jfxtras.styles.jmetro.Style;

import java.nio.charset.Charset;
import java.util.Optional;
import java.util.function.BiConsumer;

public class PrimaryStageController{

    @FXML private Parent rootPane;

    @FXML private MenuController menuController;

    @FXML private ImageView imageView;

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
    @FXML private CopyControlsPaneController<SymbolGlyph> symbolCopyController;

    @FXML private EditImageAreaController editImageAreaController;

    //only one instance for now while only one tab is available
    private final GlyphEditContext glyphEditContext;

    public PrimaryStageController(){
        this.glyphEditContext = new GlyphEditContext();
        ApplicationContext.setWorkingGlyphContext(this.glyphEditContext);
    }

    @FXML
    private void initialize(){

        rootPane.sceneProperty().addListener((obs, oldVal, newVal) -> {
            new JMetro(Style.DARK).setScene(newVal);
            newVal.getAccelerators().put(
                    new KeyCodeCombination(KeyCode.Z, KeyCombination.SHORTCUT_DOWN),
                    () -> menuController.undo()
            );
            ReactionEngine.onEvent(FileModificationEvent.class).exec(event -> this.updateTitle(newVal));
        });

        DefaultMenuActionsExecutor menuActionsExecutor = new DefaultMenuActionsExecutor(() -> (Stage)rootPane.getScene().getWindow());

        menuController.setMenuActionsExecutor(menuActionsExecutor);

        BiConsumer<Pane, Color> colorPresent = (pane, color) ->
            pane.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));

        colorPalettePane = new ColorPalettePane(ColorPalette.getAvailableColors());
        colorPalettePane.colorProperty().addListener((obs, oldVal, newVal) -> colorPresent.accept(primaryColorPresentation, newVal));
        colorPalettePane.secondaryColorProperty().addListener((obs, oldVal, newVal) -> colorPresent.accept(secondaryColorPresentation, newVal));
        colorPresent.accept(primaryColorPresentation, colorPalettePane.colorProperty().get());
        colorPresent.accept(secondaryColorPresentation, colorPalettePane.secondaryColorProperty().get());
        palettePlaceholder.getChildren().add(colorPalettePane);

        editImageAreaController.primaryColorProperty().bind(colorPalettePane.colorProperty());
        editImageAreaController.secondaryColorProperty().bind(colorPalettePane.secondaryColorProperty());

        codePageSelector.getItems().addAll(Charset.availableCharsets().values());
        codePageSelector.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null){
                charsetPaneArea.setVisible(true);
                charsetPane.charsetProperty().setValue(newVal);
                AppPreferences.getInstance().setLastCodePage(newVal);
            }else charsetPaneArea.setVisible(false);
        });
        codePageSelector.getSelectionModel().select(AppPreferences.getInstance().getLastCodePage());


        symbolDescOptionsController.widthProperty().addListener((obs, oldVal, newVal) -> {
            glyphEditContext.getFileAccessor().modify(aaf ->
                aaf.getGlyphs().get(charsetPane.selectedItemProperty().get()).setWidth(newVal.shortValue())
            );
            reloadSymbolPreview(charsetPane.selectedItemProperty().get());
        });

        symbolDescOptionsController.heightProperty().addListener((obs, oldVal, newVal) -> {
            glyphEditContext.getFileAccessor().modify(aaf ->
                    aaf.getGlyphs().get(charsetPane.selectedItemProperty().get()).setHeight(newVal.shortValue())
            );
            reloadSymbolPreview(charsetPane.selectedItemProperty().get());
        });

        charsetPane.selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal!=null){
                editImageAreaController.setImage(
                        ImageGenerator.get(glyphEditContext.getFileAccessor().getGlyph(newVal)));

                reloadSymbolPreview(newVal);

                Optional.ofNullable(glyphEditContext.getFileAccessor()).ifPresentOrElse(
                        fileAccessor -> {
                            SymbolDescription desc = fileAccessor.getGlyph(newVal).getDescription();
                            symbolDescOptionsController.setWidth((int) desc.getWidth());
                            symbolDescOptionsController.setHeight((int) desc.getHeight());
                            symbolDescOptionsController.disableControls(false);
                        },
                        () -> symbolDescOptionsController.disableControls(true))
                ;
            }
        });

        editImageAreaController.setOnClickHandler((x, y, color) ->
                this.glyphEditContext.executeAction(
                        new EditGlyphAction(
                                charsetPane.selectedItemProperty().get().shortValue(),
                                new ChangeAafFileGlyphPixelValue(
                                        glyphEditContext.getFileAccessor(),
                                        charsetPane.selectedItemProperty().get().shortValue(),
                                        y,
                                        x,
                                        (byte)ColorPalette.colorToNumb(color)
                                )
                        ),
                        () -> new GlyphUpdateEvent(charsetPane.selectedItemProperty().get().shortValue())
                )
        );

        symbolCopyController.setCopySource(() -> glyphEditContext.getFileAccessor().getGlyph(charsetPane.getSelectedIndex()));
        symbolCopyController.setPreviewFactory(glyph -> ImageResampler.resample(ImageGenerator.get(glyph), 10f));
        symbolCopyController.setOnPaste(glyph -> {
            final short index = (short)charsetPane.getSelectedIndex();
            glyphEditContext.executeAction(new EditGlyphAction(
                    index,
                    new GlyphMergeAction(
                            glyphEditContext.getFileAccessor(),
                            index,
                            glyph
                    )
            ));
        });

        ReactionEngine.onEvent(GlyphUpdateEvent.class)
                .exec(event -> reloadSymbolPreview(event.getUpdatedGlyphIndex()));

        ReactionEngine.onEvent(FileModificationEvent.class)
                .exec(event -> reloadSymbolPreview(charsetPane.getSelectedIndex()));

    }

    private void reloadSymbolPreview(int index){
        if(index != charsetPane.selectedItemProperty().get()) charsetPane.selectSymbol(index);
        else{
            editImageAreaController.setImage(
                    ImageGenerator.get(glyphEditContext.getFileAccessor().getGlyph(index))
            );
        }
    }

    private void updateTitle(Scene scene){
        String title = Optional.ofNullable(glyphEditContext)
                .map(GlyphEditContext::getFileAccessor)
                .map(FileAccessor::getFileNameWithModifiedMarker)
                .orElse("");
        ((Stage)scene.getWindow()).setTitle(title);
    }

}
