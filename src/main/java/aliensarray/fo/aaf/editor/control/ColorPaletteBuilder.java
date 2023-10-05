package aliensarray.fo.aaf.editor.control;

import aliensarray.fo.aaf.editor.controller.ColorPaletteController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.List;

/**
 * Color palette builder. Generates pane with ui controls and controller with properties
 * @author lucii7vel
 */
public class ColorPaletteBuilder{

    private static final double COLOR_PREVIEW_SIZE = 20d;

    private final List<Color> colors;
    private Pane root;
    private ColorPaletteController colorPaletteController;
    private int maxWidth = -1;

    public ColorPaletteBuilder(List<Color> colors){
        this.colors = colors;
    }

    public ColorPaletteBuilder(List<Color> colors, int maxWidth){
        this(colors);
        this.maxWidth = maxWidth;
    }

    public void build(){

        HBox hBox = new HBox();
        VBox buttonPane = new VBox();
        colorPaletteController = new ColorPaletteController(colors);

        StackPane previewPane = new StackPane();
        previewPane.setPrefWidth(COLOR_PREVIEW_SIZE * 2);
        previewPane.setPrefHeight(COLOR_PREVIEW_SIZE * 2);
        Pane primaryColorPreview = buildPreviewPane(colorPaletteController.colorProperty().get());
        Pane secondaryColorPreview = buildPreviewPane(colorPaletteController.secondaryColorProperty().get());
        primaryColorPreview.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
            secondaryColorPreview.setTranslateX(newVal.getWidth()/2);
            secondaryColorPreview.setTranslateY(newVal.getHeight()/2);
        });
        previewPane.getChildren().addAll(secondaryColorPreview, primaryColorPreview);
        previewPane.setAlignment(Pos.TOP_LEFT);

        colorPaletteController.colorProperty().addListener((obs, oldVal, newVal) -> changePreviewColor(primaryColorPreview, newVal));
        colorPaletteController.secondaryColorProperty().addListener((obs, oldVal, newVal) -> changePreviewColor(secondaryColorPreview, newVal));

        hBox.getChildren().add(previewPane);
        hBox.getChildren().add(buttonPane);

        HBox row = new HBox();
        buttonPane.getChildren().add(row);
        for(int i = 0; i < colorPaletteController.getButtons().size(); i++){
            if(i != 0 && i % maxWidth == 0){
                row = new HBox();
                buttonPane.getChildren().add(row);
            }
            row.getChildren().add(colorPaletteController.getButtons().get(i));
        }

        this.root = hBox;
    }

    private Pane buildPreviewPane(Color color){
        HBox pane = new HBox();
        pane.setMaxSize(COLOR_PREVIEW_SIZE, COLOR_PREVIEW_SIZE);
        pane.setMinSize(COLOR_PREVIEW_SIZE, COLOR_PREVIEW_SIZE);
        changePreviewColor(pane, color);
        return pane;
    }

    private void changePreviewColor(Pane pane, Color color){
        pane.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
        Color invertColor = color.invert();
        pane.setStyle(String.format("-fx-border-color: rgb(%s, %s, %s)",
                Math.round(invertColor.getRed()*255),
                Math.round(invertColor.getGreen()*255),
                Math.round(invertColor.getBlue()*255))
        );
    }

    public Pane getPane(){
        return root;
    }

    public ColorPaletteController getController(){
        return this.colorPaletteController;
    }

}
