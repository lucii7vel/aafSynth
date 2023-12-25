package aliensarray.fo.aaf.editor.event;


import aliensarray.fo.aaf.editor.app.FileAccessor;
import aliensarray.fo.aaf.editor.app.Localization;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.WindowEvent;

import java.util.Optional;
import java.util.function.Supplier;

public class UnsavedChangesCheckHandler implements EventHandler<WindowEvent>{

    private final Supplier<FileAccessor> fileAccessor;

    public UnsavedChangesCheckHandler(Supplier<FileAccessor> fileAccessor){
        this.fileAccessor = fileAccessor;
    }

    @Override
    public void handle(WindowEvent event){
        Optional<FileAccessor> fileAccessorOpt = Optional.ofNullable(fileAccessor.get());
        if(fileAccessorOpt.isPresent() && fileAccessorOpt.get().isModified()){
            Optional<ButtonType> response = new Alert(Alert.AlertType.WARNING, Localization.get("ui.messages.warning.unsaved.exit"), ButtonType.YES, ButtonType.NO).showAndWait();
            if(response.isPresent() && response.get().equals(ButtonType.NO)) event.consume();
        }
    }

}
