package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.AppContext;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;

import java.util.stream.Stream;

public class MenuController{

    @FXML private Menu fileMenu;
    @FXML private MenuItem openFileItem;
    @FXML private MenuItem saveFileItem;
    @FXML private MenuItem saveFileAsItem;

    private MenuActionsExecutor actionsExecutor;

    public void setMenuActionsExecutor(MenuActionsExecutor actionsExecutor){

        this.actionsExecutor = actionsExecutor;

        this.fileMenu.setOnShowing(event ->
            Stream.of(
                    this.saveFileItem,
                    this.saveFileAsItem
            ).forEach(menuItem -> menuItem.setDisable(AppContext.getEditingFile() == null))
        );

        openFileItem.setOnAction(actionsExecutor::openFile);
        saveFileItem.setOnAction(actionsExecutor::saveFile);
        saveFileAsItem.setOnAction(actionsExecutor::saveFileAs);

    }

}
