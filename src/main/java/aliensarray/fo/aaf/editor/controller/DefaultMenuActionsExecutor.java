package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.ApplicationContext;
import aliensarray.fo.aaf.editor.app.GlyphEditContext;
import aliensarray.fo.aaf.editor.app.AppPreferences;
import aliensarray.fo.aaf.editor.app.Localization;
import aliensarray.fo.aaf.editor.app.event.FileModificationEvent;
import aliensarray.fo.aaf.editor.controller.menu.actions.DefaultUndoAction;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class DefaultMenuActionsExecutor implements MenuActionsExecutor{

    private final Supplier<Stage> ownerSupplier;

    private final Consumer<ActionEvent> undoConsumer;

    public DefaultMenuActionsExecutor(Supplier<Stage> ownerSupplier){
        this.ownerSupplier = ownerSupplier;
        this.undoConsumer = new DefaultUndoAction();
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
                getGlyphEditContext().setEditingFileRaw(file);
                ownerSupplier.get().setTitle(file.getName());
            }catch(IOException e){
                new Alert(Alert.AlertType.ERROR, "", ButtonType.OK).showAndWait();
            }
        });

    }

    private void saveFile(File file){

        try(FileOutputStream fileOs = new FileOutputStream(file)){
            fileOs.write(getGlyphEditContext().getFileAccessor().getBytes());
        }catch(IOException e){
            parseFileIOException(e);
        }

    }

    private void parseFileIOException(IOException e){
        LoggerFactory.getLogger(this.getClass()).error("Can't save file", e);
        new Alert(Alert.AlertType.ERROR, Localization.get("ui.messages.error.io.exception"), ButtonType.OK)
                .showAndWait();
    }

    @Override
    public void saveFile(ActionEvent event){
        try{
            getGlyphEditContext().getFileAccessor().save();
        }catch(IOException e){
            parseFileIOException(e);
        }
        new FileModificationEvent().throwEvent();
    }

    @Override
    public void saveFileAs(ActionEvent event){

        FileChooser fileChooser = createFileChooser();
        fileChooser.setInitialFileName(getGlyphEditContext().getFileAccessor().getFileName());

        Optional<File> fileOpt = Optional.ofNullable(fileChooser.showSaveDialog(ownerSupplier.get()));
        if(fileOpt.isEmpty()) return;
        try{
            saveFile(fileOpt.get());
            if(!fileOpt.get().equals(getGlyphEditContext().getFileAccessor().getOriginalFile())){
                getGlyphEditContext().getFileAccessor().changeFile(fileOpt.get());
            }
        }catch(IOException e){
            parseFileIOException(e);
        }catch(NoSuchAlgorithmException e){
            LoggerFactory.getLogger(this.getClass()).error(e.getMessage(), e);
        }

    }

    @Override
    public void undo(ActionEvent event){
        this.undoConsumer.accept(event);
    }

    private GlyphEditContext getGlyphEditContext(){
        Optional<GlyphEditContext> glyphEditContext = Optional.ofNullable(ApplicationContext.getGlyphEditContext());
        if(glyphEditContext.isEmpty()) throw new IllegalStateException("Edit glyph context is not set");
        return glyphEditContext.get();
    }

}
