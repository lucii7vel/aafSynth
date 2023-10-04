package aliensarray.fo.aaf.editor.controller.model;

import aliensarray.fo.aaf.editor.controller.MenuController;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.util.List;
import java.util.Map;

public class AppShortcuts{

    private static final List<KeyCombinationAction<MenuController>> menuActionsShortcuts = List.of(
            KeyCombinationAction.of(new KeyCodeCombination(KeyCode.Z, KeyCombination.SHORTCUT_DOWN), MenuController::undo)
    );

    private final MenuController menuController;

    public AppShortcuts(MenuController menuController){
        this.menuController = menuController;
    }

    public void putAccelerators(Scene scene){

        final Map<KeyCombination, Runnable> accelerators = scene.getAccelerators();

        menuActionsShortcuts.forEach(
                shortcut -> accelerators.put(
                        shortcut.keyCombination(),
                        () -> shortcut.action().accept(menuController)
                )
        );

    }

}
