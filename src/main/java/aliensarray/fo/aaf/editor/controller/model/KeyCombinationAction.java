package aliensarray.fo.aaf.editor.controller.model;

import javafx.scene.input.KeyCombination;

import java.util.function.Consumer;

public record KeyCombinationAction<T>(KeyCombination keyCombination, Consumer<T> action){

    public static<T> KeyCombinationAction<T> of(KeyCombination keyCombination, Consumer<T> action){
        return new KeyCombinationAction<>(keyCombination, action);
    }

}
