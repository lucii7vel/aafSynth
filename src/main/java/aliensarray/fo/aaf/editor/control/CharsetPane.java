package aliensarray.fo.aaf.editor.control;

import aliensarray.fo.aaf.editor.app.Styles;
import aliensarray.fo.aaf.editor.control.factory.SymbolButtonFactory;
import aliensarray.fo.aaf.types.AafBytes;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.HPos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

public class CharsetPane extends GridPane{

    private static final int TABLE_WIDTH = 16;
    private static final int PREF_SYMBOL_SIZE = 30;
    private static final String S_BUTTON_STYLE = "symbol-table-button";

    private final ObjectProperty<Charset> charsetProperty;
    private final ReadOnlyObjectWrapper<Integer> selectedItemProperty;
    private final Function<Character, Button> buttonFactory;

    public CharsetPane(){
        super.getStyleClass().add(Styles.CLASS_APP_BACKGROUND);
        charsetProperty = new SimpleObjectProperty<>();
        selectedItemProperty = new ReadOnlyObjectWrapper<>();
        AtomicInteger symbolCounter = new AtomicInteger(0);
        this.buttonFactory = new SymbolButtonFactory();
        charsetProperty.addListener((obs, oldVal, newVal) -> {
            if(newVal!=null){
                super.getChildren().clear();
                int row = 0;
                int column = 0;
                for(char symbol : newVal.decode(ByteBuffer.wrap(AafBytes.supported())).array()){
                    Button symbolButton = this.buttonFactory.apply(symbol);
                    final int index = symbolCounter.getAndIncrement();
                    symbolButton.setOnAction(event -> selectedItemProperty.setValue(index));
                    super.add(symbolButton, column, row);
                    GridPane.setHalignment(symbolButton, HPos.CENTER);
                    column++;
                    if(column == TABLE_WIDTH){
                        row++;
                        column = 0;
                    }
                }
            }
        });
    }



    public ObjectProperty<Charset> charsetProperty(){
        return charsetProperty;
    }

    public ReadOnlyObjectProperty<Integer> selectedItemProperty(){
        return this.selectedItemProperty.getReadOnlyProperty();
    }

}
