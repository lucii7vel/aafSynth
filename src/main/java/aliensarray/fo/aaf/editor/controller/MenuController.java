package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.ApplicationContext;
import aliensarray.fo.aaf.editor.app.GlyphEditContext;
import aliensarray.fo.aaf.editor.app.actions.EditGlyphAction;
import aliensarray.fo.aaf.editor.app.event.GlyphUpdateEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;

import java.util.Optional;
import java.util.stream.Stream;

public class MenuController{

    @FXML private Menu fileMenu;
    @FXML private MenuItem openFileItem;
    @FXML private MenuItem saveFileItem;
    @FXML private MenuItem saveFileAsItem;

    @FXML private Menu editMenu;
    @FXML private MenuItem undoItem;

    private MenuActionsExecutor actionsExecutor;

    public void setMenuActionsExecutor(MenuActionsExecutor actionsExecutor){

        this.actionsExecutor = actionsExecutor;

        this.fileMenu.setOnShowing(event ->
            Stream.of(
                    this.saveFileItem,
                    this.saveFileAsItem
            ).forEach(menuItem -> menuItem.setDisable(!isFileOpened()))
        );

        openFileItem.setOnAction(actionsExecutor::openFile);
        saveFileItem.setOnAction(actionsExecutor::saveFile);
        saveFileAsItem.setOnAction(actionsExecutor::saveFileAs);

        this.editMenu.setOnShowing(event -> this.undoItem.setDisable(!isUndoActionsAvailable()));
        this.undoItem.setOnAction(event -> {
            EditGlyphAction action = ApplicationContext.getGlyphEditContext().popAction();
            action.undo();
            new GlyphUpdateEvent(action.getGlyphIndex()).throwEvent();
        });

    }

    private boolean isFileOpened(){
        Optional<GlyphEditContext> editContext = Optional.ofNullable(ApplicationContext.getGlyphEditContext());
        return editContext.isPresent() && editContext.get().getEditingFile() != null;
    }

    private boolean isUndoActionsAvailable(){
        Optional<GlyphEditContext> editContext = Optional.ofNullable(ApplicationContext.getGlyphEditContext());
        return editContext.isPresent() && !editContext.get().isActionsStackEmpty();
    }

}
