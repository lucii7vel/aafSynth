package aliensarray.fo.aaf.editor.controller;

import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;

public class MenuController{

    @FXML private MenuItem openFileItem;
    @FXML private MenuItem saveFileItem;
    @FXML private MenuItem saveFileAsItem;

    private MenuActionsExecutor actionsExecutor;

    public void setMenuActionsExecutor(MenuActionsExecutor actionsExecutor){

        this.actionsExecutor = actionsExecutor;

        openFileItem.setOnAction(actionsExecutor::openFile);
        openFileItem.setOnAction(actionsExecutor::saveFile);
        saveFileAsItem.setOnAction(actionsExecutor::saveFileAs);

    }

}
