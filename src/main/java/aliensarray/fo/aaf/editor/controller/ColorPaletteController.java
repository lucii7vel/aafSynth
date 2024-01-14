package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.control.ColorButton;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.input.MouseButton;
import javafx.scene.paint.Color;

import java.util.List;

public class ColorPaletteController{

    private final ReadOnlyObjectWrapper<Color> colorProperty;
    private final ReadOnlyObjectWrapper<Color> secondaryColorProperty;
    private final List<ColorButton> buttons;

    public ColorPaletteController(List<Color> colors){
        colorProperty = new ReadOnlyObjectWrapper<>();
        secondaryColorProperty = new ReadOnlyObjectWrapper<>();
        buttons = colors.stream()
                .map(this::createButton)
                .toList();

        if(!colors.isEmpty()){
            colorProperty.set(colors.get(0));
            secondaryColorProperty.set(colors.get(colors.size() - 1));
        }
    }

    private ColorButton createButton(Color color){
        ColorButton colorButton = new ColorButton(color);
        colorButton.setOnMouseClicked(mouseEvent -> {
            if(mouseEvent.getButton().equals(MouseButton.PRIMARY)){
                colorProperty.set(color);
            }else if(mouseEvent.getButton().equals(MouseButton.SECONDARY)){
                secondaryColorProperty.set(color);
            }
        });
        return colorButton;
    }

    public List<ColorButton> getButtons(){
        return this.buttons;
    }

    public ReadOnlyObjectProperty<Color> colorProperty(){
        return colorProperty.getReadOnlyProperty();
    }

    public ReadOnlyObjectProperty<Color> secondaryColorProperty(){
        return secondaryColorProperty.getReadOnlyProperty();
    }

    public void selectPrimaryColor(int i){
        if(i >= 0 && buttons.size() > i) colorProperty.set(buttons.get(i).getColor());
    }

    public void selectSecondaryColor(int i){
        if(i >= 0 && buttons.size() > i) secondaryColorProperty.set(buttons.get(i).getColor());
    }

}
