package aliensarray.fo.aaf.editor.control;

import aliensarray.fo.aaf.editor.app.Styles;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

public class ColorButton extends Button{

    public static final String STYLE_CLASS = "color-button";

    private final ObjectProperty<Color> colorProperty;

    public ColorButton(Color color){
        super();
        super.getStylesheets().add(Styles.CONTROLS);
        super.getStyleClass().add(STYLE_CLASS);
        this.colorProperty = new SimpleObjectProperty<>();
        colorProperty.addListener((obs, oldVal, newVal) -> {
            if(newVal != null) super.setBackground(new Background(new BackgroundFill(newVal, CornerRadii.EMPTY, Insets.EMPTY)));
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

}
