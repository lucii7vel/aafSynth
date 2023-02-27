package aliensarray.fo.aaf.editor.control;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.geometry.Insets;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

import java.util.List;
import java.util.function.Function;

/**
 * Pane which allows to select primary and secondary colors
 * @author lucii7vel
 */
public class ColorPalettePane extends HBox{

    private static final double PANE_INSETS = 5d;

    private final ReadOnlyObjectWrapper<Color> colorProperty;
    private final ReadOnlyObjectWrapper<Color> secondaryColorProperty;

    public ColorPalettePane(List<Color> colors){
        super();
        super.setPadding(new Insets(PANE_INSETS));

        colorProperty = new ReadOnlyObjectWrapper<>();
        secondaryColorProperty = new ReadOnlyObjectWrapper<>();

        final Function<Color, ColorButton> buttonFactory = color -> {
            ColorButton colorButton = new ColorButton(color);
            colorButton.setOnMouseClicked(mouseEvent -> {
                if(mouseEvent.getButton().equals(MouseButton.PRIMARY)){
                    colorProperty.set(color);
                }else if(mouseEvent.getButton().equals(MouseButton.SECONDARY)){
                    secondaryColorProperty.set(color);
                }
            });
            return colorButton;
        };

        colors.stream().map(buttonFactory).forEach(super.getChildren()::add);

        if(!colors.isEmpty()){
            colorProperty.set(colors.get(0));
            secondaryColorProperty.set(colors.get(colors.size() - 1));
        }

    }

    public ReadOnlyObjectProperty<Color> colorProperty(){
        return colorProperty.getReadOnlyProperty();
    }

    public ReadOnlyObjectProperty<Color> secondaryColorProperty(){
        return secondaryColorProperty.getReadOnlyProperty();
    }

}
