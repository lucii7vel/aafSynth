package aliensarray.fo.aaf.editor.control;

import aliensarray.fo.aaf.editor.control.factory.SymbolButtonFactory;
import aliensarray.fo.aaf.types.AafBytes;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

public class CharsetSelectControl extends ScrollPane{

    private final Pane content;

    private final ObjectProperty<Charset> charsetProperty;
    private final ReadOnlyObjectWrapper<Integer> selectedItemProperty;
    private final Function<Character, Button> buttonFunction;
    private final AtomicInteger symbolsCount;

    public CharsetSelectControl(){
        super();
        this.content = new FlowPane();
        super.setContent(content);
        charsetProperty = new ReadOnlyObjectWrapper<>();
        this.selectedItemProperty = new ReadOnlyObjectWrapper<>();
        this.buttonFunction = new SymbolButtonFactory();
        this.symbolsCount = new AtomicInteger(0);
        super.setFitToWidth(true);
        this.charsetProperty.addListener((obs, oldVal, newVal) -> setCharset(newVal));
    }

    private void setCharset(Charset charset){
        this.content.getChildren().clear();
        char[] symbols = charset.decode(ByteBuffer.wrap(AafBytes.supported())).array();
        symbolsCount.set(0);
        for(char symbol : symbols){
            Button symbolButton = this.buttonFunction.apply(symbol);
            final int index = symbolsCount.getAndIncrement();
            symbolButton.setOnAction(event -> selectedItemProperty.setValue(index));
            content.getChildren().add(symbolButton);
        }
    }

    public ObjectProperty<Charset> charsetProperty(){
        return charsetProperty;
    }

    public ReadOnlyObjectProperty<Integer> selectedItemProperty(){
        return this.selectedItemProperty.getReadOnlyProperty();
    }

    public int getSelectedIndex(){
        return this.selectedItemProperty.get();
    }

    public void selectSymbol(int i){
        if(i < 0 || i > symbolsCount.get()) throw new IllegalArgumentException("Invalid char index");
        this.selectedItemProperty.set(i);
    }

}
