package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.controller.model.TransformMenuExecutor;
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

    @FXML public Menu transformationMenu;
    @FXML public MenuItem invertHorizontallyItem;
    @FXML public MenuItem invertVerticallyItem;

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

        this.transformationMenu.setOnShowing(event -> {
            Stream.of(
                    invertHorizontallyItem,
                    invertVerticallyItem
            ).forEach(menuItem -> menuItem.setDisable(!ApplicationFilters.getInstance().isFileOpened()
                    || !ApplicationFilters.getInstance().isGlyphEditInAction()));
            event.consume();
        });

    }

    public void setTransformMenuExecutor(TransformMenuExecutor transformMenuExecutor){
        this.invertHorizontallyItem.setOnAction(transformMenuExecutor::invertHorizontally);
        this.invertVerticallyItem.setOnAction(transformMenuExecutor::invertVertically);
    }

    public void undo(){
        this.undoItem.fire();
    }

}
