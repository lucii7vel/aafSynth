package aliensarray.fo.aaf.editor.controller;

import javafx.event.ActionEvent;

/**
 * Interface for handling MenuController's actions
 * @author lucii7vek
 */
public interface MenuActionsExecutor{

    void openFile(ActionEvent event);
    void saveFile(ActionEvent event);
    void saveFileAs(ActionEvent event);
    void undo(ActionEvent event);

}
