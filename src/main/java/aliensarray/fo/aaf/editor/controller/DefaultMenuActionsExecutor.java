package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.AppContext;
import aliensarray.fo.aaf.editor.app.AppPreferences;
import aliensarray.fo.aaf.editor.app.Localization;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Optional;
import java.util.function.Supplier;

public class DefaultMenuActionsExecutor implements MenuActionsExecutor{

    private final Supplier<Stage> ownerSupplier;

    public DefaultMenuActionsExecutor(Supplier<Stage> ownerSupplier){
        this.ownerSupplier = ownerSupplier;
    }

    private FileChooser createFileChooser(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(Localization.get("ui.file.format.aaf"), "*.aaf","*.AAF")
        );
        return fileChooser;
    }

    @Override
    public void openFile(ActionEvent event){

        FileChooser fileChooser = createFileChooser();

        File initialDirectory = new File(AppPreferences.getInstance().getLastLocation());

        if(initialDirectory.exists()) fileChooser.setInitialDirectory(initialDirectory);
        else LoggerFactory.getLogger(this.getClass())
                .warn("Can't open last location because selected directory {} doesn't exists", initialDirectory.getAbsoluteFile());


        Optional<File> fileOpt = Optional.ofNullable(fileChooser.showOpenDialog(ownerSupplier.get()));
        fileOpt.ifPresent(file -> {
            try{
                AppPreferences.getInstance().setLastLocation(file.getParent());
                AppContext.setEditingFileRaw(file);
                ownerSupplier.get().setTitle(file.getName());
            }catch(IOException e){
                new Alert(Alert.AlertType.ERROR, "", ButtonType.OK).showAndWait();
            }
        });

    }

    private void saveFile(File file){

        try(FileOutputStream fileOs = new FileOutputStream(file)){
            fileOs.write(AppContext.getEditingFile().getBytes());
        }catch(IOException e){
            LoggerFactory.getLogger(this.getClass()).error("Can't save file", e);
            new Alert(Alert.AlertType.ERROR, Localization.get("ui.messages.error.io.exception"), ButtonType.OK)
                    .showAndWait();
        }

    }

    @Override
    public void saveFile(ActionEvent event){
        this.saveFile(AppContext.getEditingFileRaw());
    }

    @Override
    public void saveFileAs(ActionEvent event){

        FileChooser fileChooser = createFileChooser();

        Optional<File> fileOpt = Optional.ofNullable(fileChooser.showSaveDialog(ownerSupplier.get()));
        fileOpt.ifPresent(this::saveFile);

    }
}
