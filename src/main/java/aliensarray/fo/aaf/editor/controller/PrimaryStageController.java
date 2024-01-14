package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.*;
import aliensarray.fo.aaf.editor.app.actions.*;
import aliensarray.fo.aaf.editor.app.event.FileModificationEvent;
import aliensarray.fo.aaf.editor.app.event.GlyphUpdateEvent;
import aliensarray.fo.aaf.editor.control.CharsetPane;
import aliensarray.fo.aaf.editor.control.ColorPaletteBuilder;
import aliensarray.fo.aaf.editor.controller.model.AppShortcuts;
import aliensarray.fo.aaf.editor.data.ColorPalette;
import aliensarray.fo.aaf.editor.event.HotKeyEvent;
import aliensarray.fo.aaf.editor.util.AnyObjectFilter;
import aliensarray.lucii7vel.listen2j.ReactionEngine;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import jfxtras.styles.jmetro.JMetro;
import jfxtras.styles.jmetro.Style;

import java.nio.charset.Charset;
import java.util.Optional;
import java.util.function.Predicate;

public class PrimaryStageController{

    @FXML private Parent rootPane;

    @FXML private MenuController menuController;

    @FXML private ImageView imageView;

    @FXML private ScrollPane editAreaScrollPane;
    @FXML private HBox editAreaHBox;
    @FXML private VBox editAreaVBox;

    @FXML private HBox palettePlaceholder;
    private ColorPaletteController colorPaletteController;

    @FXML private ComboBox<Charset> codePageSelector;
    @FXML private ScrollPane charsetPaneArea;
    @FXML private CharsetPane charsetPane;

    @FXML private SymbolDescOptionsController symbolDescOptionsController;
    @FXML private CopyControlsPaneController<SymbolGlyph> symbolCopyController;

    @FXML private EditImageAreaController editImageAreaController;

    private static final int COLOR_PALETTE_WIDTH_IN_BUTTONS = 5;

    //only one instance for now while only one tab is available
    private final GlyphEditContext glyphEditContext;

    public PrimaryStageController(){
        this.glyphEditContext = new GlyphEditContext();
        ApplicationContext.setWorkingGlyphContext(this.glyphEditContext);
    }

    @FXML
    private void initialize(){

        final AppShortcuts appShortcuts = new AppShortcuts(menuController);

        rootPane.sceneProperty().addListener((obs, oldVal, newVal) -> {
            new JMetro(Style.DARK).setScene(newVal);
            appShortcuts.putAccelerators(newVal);
            menuController.setMenuActionsExecutor(new DefaultMenuActionsExecutor(() -> (Stage)newVal.getWindow()));
            ReactionEngine.onEvent(FileModificationEvent.class).exec(event -> this.updateTitle(newVal));
        });

        ColorPaletteBuilder colorPaletteBuilder = new ColorPaletteBuilder(
                ColorPalette.getAvailableColors(),
                COLOR_PALETTE_WIDTH_IN_BUTTONS
        );
        colorPaletteBuilder.build();
        this.colorPaletteController = colorPaletteBuilder.getController();
        palettePlaceholder.getChildren().add(colorPaletteBuilder.getPane());

        editImageAreaController.primaryColorProperty().bind(colorPaletteController.colorProperty());
        editImageAreaController.secondaryColorProperty().bind(colorPaletteController.secondaryColorProperty());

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

        editImageAreaController.setDrawHandler(drawTargets -> {
            this.glyphEditContext.executeAction(
                    new EditGlyphAction(
                            charsetPane.selectedItemProperty().get().shortValue(),
                            new ActionChain(drawTargets.stream()
                                    .map(pdt -> new ChangeAafFileGlyphPixelValue(
                                            glyphEditContext.getFileAccessor(),
                                            charsetPane.selectedItemProperty().get().shortValue(),
                                            pdt.y(),
                                            pdt.x(),
                                            (byte)ColorPalette.colorToNumb(pdt.color())
                                    ))
                                    .map(Action.class::cast)
                                    .toArray(Action[]::new))
                    )
            );
        });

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

        ReactionEngine.onEvent(HotKeyEvent.class)
                .exec(event -> selectColor(event.getKeyEvent()));

    }

    private void reloadSymbolPreview(int index){
        if(index != charsetPane.selectedItemProperty().get()) charsetPane.selectSymbol(index);
        else{
            editImageAreaController.setImage(
                    ImageGenerator.get(glyphEditContext.getFileAccessor().getGlyph(index))
            );
        }
    }

    private void selectColor(KeyEvent event){
        Predicate<String> availableButtonsFilter = AnyObjectFilter.of(
                "0", "1", "2", "3", "4", "5", "6", "7", "8", "9");
        if(availableButtonsFilter.test(event.getCode().getChar())){
            int colorIndex = Integer.parseInt(event.getCode().getChar());
            if(!event.isAltDown())
                colorPaletteController.selectPrimaryColor(colorIndex);
            else
                colorPaletteController.selectSecondaryColor(colorIndex);
        }
    }

    private void updateTitle(Scene scene){
        String title = Optional.ofNullable(glyphEditContext)
                .map(GlyphEditContext::getFileAccessor)
                .map(FileAccessor::getFileNameWithModifiedMarker)
                .orElse("");
        ((Stage)scene.getWindow()).setTitle(title);
    }

    public FileAccessor getEditFileAccessor(){
        return glyphEditContext.getFileAccessor();
    }

}
