package aliensarray.fo.aaf.editor.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;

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

        this.fileMenu.setOnShowing(event ->
            Stream.of(
                    this.saveFileItem,
                    this.saveFileAsItem
            ).forEach(menuItem -> menuItem.setDisable(!ApplicationFilters.getInstance().isFileOpened()))
        );

        openFileItem.setOnAction(actionsExecutor::openFile);
        saveFileItem.setOnAction(actionsExecutor::saveFile);
        saveFileAsItem.setOnAction(actionsExecutor::saveFileAs);

        this.editMenu.setOnShowing(event -> this.undoItem.setDisable(ApplicationFilters.getInstance().isActionsStackEmpty()));
        this.undoItem.setOnAction(actionsExecutor::undo);

    }

    public void undo(){
        this.undoItem.fire();
    }

}
