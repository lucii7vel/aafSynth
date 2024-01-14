package aliensarray.fo.aaf.editor.control;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

public class ColorButton extends Button{

    public static final String STYLE_CLASS = "color-button";
    private static final double FIXED_BUTTON_SIZE = 15d;

    private final ObjectProperty<Color> colorProperty;

    public ColorButton(Color color){
        super("");
        super.getStyleClass().add(STYLE_CLASS);
        super.setMaxSize(FIXED_BUTTON_SIZE, FIXED_BUTTON_SIZE);
        this.colorProperty = new SimpleObjectProperty<>();
        colorProperty.addListener((obs, oldVal, newVal) -> {
            WritableImage writableImage = new WritableImage(1, 1);
            writableImage.getPixelWriter().setColor(0, 0, newVal);
            ImageView graphics = new ImageView(writableImage);
            graphics.setFitWidth(FIXED_BUTTON_SIZE);
            graphics.setFitHeight(FIXED_BUTTON_SIZE);
            if(newVal != null) super.setGraphic(graphics);
        });

        colorProperty.setValue(color);

        super.widthProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal != null){
                super.setMinHeight(newVal.doubleValue());
                super.setPrefHeight(newVal.doubleValue());
            }
        });

        super.setOnMouseEntered(event -> {
            super.setScaleX(1.1d);
            super.setScaleY(1.1d);
            super.pseudoClassStateChanged(PseudoClass.getPseudoClass("hover"), true);
        });

        super.setOnMouseExited(event -> {
            super.setScaleX(1.0d);
            super.setScaleY(1.0d);
            super.pseudoClassStateChanged(PseudoClass.getPseudoClass("hover"), false);
        });

    }

    public Color getColor(){
        return this.colorProperty.get();
    }

}
