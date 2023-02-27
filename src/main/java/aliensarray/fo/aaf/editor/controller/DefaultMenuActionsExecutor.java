package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.AppContext;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.function.Supplier;

public class DefaultMenuActionsExecutor implements MenuActionsExecutor{

    private final Supplier<Stage> ownerSupplier;

    public DefaultMenuActionsExecutor(Supplier<Stage> ownerSupplier){
        this.ownerSupplier = ownerSupplier;
    }

    private FileChooser createFileChooser(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("AAF Font", "*.aaf"));
        return fileChooser;
    }

    @Override
    public void openFile(ActionEvent event){

        FileChooser fileChooser = createFileChooser();

        Optional<File> fileOpt = Optional.ofNullable(fileChooser.showOpenDialog(ownerSupplier.get()));
        fileOpt.ifPresent(file -> {
            try{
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
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, ResourceBundle.getBundle("strings").getString("ui.messages.error.io.exception"), ButtonType.OK)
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
