package aliensarray.fo.aaf.editor.control.factory;

import javafx.scene.control.Button;

import java.util.function.Function;

public class SymbolButtonFactory implements Function<Character, Button>{

    private static final int PREF_SYMBOL_SIZE = 30;

    @Override
    public Button apply(Character character){

        Button button = new Button(String.valueOf(character));
        button.setPrefSize(PREF_SYMBOL_SIZE, PREF_SYMBOL_SIZE);
        button.setMinSize(PREF_SYMBOL_SIZE, PREF_SYMBOL_SIZE);
        button.setWrapText(true);
        return button;

    }

}
