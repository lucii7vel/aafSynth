package aliensarray.fo.aaf.editor.control;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.stream.IntStream;

public class PixelPane extends VBox{

    private final ReadOnlyObjectWrapper<Integer> pixelWidthProperty;
    private final ReadOnlyObjectWrapper<Integer> pixelHeightProperty;

    private BiConsumer<MouseEvent, PixelCell> onClickHandler;

    private final Supplier<PixelCell> cellFactory;

    public PixelPane(){
        super();

        pixelHeightProperty = new ReadOnlyObjectWrapper<>(0);
        pixelWidthProperty = new ReadOnlyObjectWrapper<>(0);

        final AtomicBoolean blockResize = new AtomicBoolean(false);
        this.cellFactory = () -> {
            PixelCell cell = new PixelCell();
            super.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
                if(!blockResize.get()){
                    blockResize.set(true);
                    int pixelPrefSize = Math.round((float)Math.max(newVal.getWidth()/pixelWidthProperty.get(), newVal.getHeight()/pixelHeightProperty.get()));
                    cell.setPrefHeight(pixelPrefSize);
                    cell.setPrefWidth(pixelPrefSize);
                    cell.setOnMouseClick(onClickHandler);
                    blockResize.set(false);
                }
            });
            return cell;
        };

        final Supplier<HBox> rowFactory = () -> {
            HBox row = new HBox();
            IntStream.range(0, pixelWidthProperty.get()).forEach(i -> row.getChildren().add(cellFactory.get()));
            return row;
        };

        pixelWidthProperty.addListener((obs, oldVal, newVal) -> {
            if(oldVal < newVal){
                super.getChildren().forEach(row -> ((HBox)row).getChildren().addAll(IntStream.range(0, newVal - oldVal).mapToObj(j -> cellFactory.get()).toArray(PixelCell[]::new)));
            }else if(oldVal > newVal){
                IntStream.range(0, oldVal - newVal).forEach(i -> super.getChildren().forEach(row -> ((HBox)row).getChildren().remove(newVal - 1, oldVal - 1)));
            }
        });

        pixelHeightProperty.addListener((obs, oldVal, newVal) -> {
            if(oldVal > newVal){
                IntStream.range(0, oldVal - newVal).forEach(i -> super.getChildren().remove(super.getChildren().size() - 1));
            }else if(oldVal < newVal){
                IntStream.range(0, newVal - oldVal).forEach(i -> super.getChildren().add(rowFactory.get()));
            }
        });

    }

    public PixelPane(Node... children){
        throw new UnsupportedOperationException();
    }

    public void setOnMouseClick(BiConsumer<MouseEvent, PixelCell> onClickHandler){
        this.onClickHandler = onClickHandler;
    }

    public void setPixelWidth(int pixelWidth){
        this.pixelWidthProperty.setValue(pixelWidth);
    }

    public void setPixelHeight(int pixelHeight){
        this.pixelHeightProperty.setValue(pixelHeight);
    }

}
