package aliensarray.fo.aaf.editor.control;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.function.BiConsumer;

/**
 * Cell which represents one pixel
 * @author lucii7vel
 */
public class PixelCell extends Pane{

    private final ReadOnlyObjectWrapper<Color> colorProperty;
    private EventHandler<MouseEvent> clickHandler;

    public PixelCell(Node... children){
        throw new UnsupportedOperationException();
    }

    public PixelCell(){

        this.colorProperty = new ReadOnlyObjectWrapper<>();

        this.colorProperty.addListener((obs, oldVal, newVal) -> {
            if(newVal != oldVal){
                super.setBackground(new Background(new BackgroundFill(newVal, CornerRadii.EMPTY, Insets.EMPTY)));
            }
        });
        this.colorProperty.setValue(Color.BLACK);

        super.setOnMouseClicked(event -> clickHandler.handle(event));

    }

    public void setOnMouseClick(BiConsumer<MouseEvent, PixelCell> clickHandler){
        this.clickHandler = event -> clickHandler.accept(event, this);
    }

    public void setColor(Color color){
        this.colorProperty.setValue(color);
    }

}
