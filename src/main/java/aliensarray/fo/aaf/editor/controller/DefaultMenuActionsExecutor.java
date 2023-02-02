package aliensarray.fo.aaf.editor.controller;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.event.ActionEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.Optional;
import java.util.function.Supplier;

public class DefaultMenuActionsExecutor implements MenuActionsExecutor{

    private final Supplier<Stage> ownerSupplier;

    private final ReadOnlyObjectWrapper<File> openedFileProperty;

    public DefaultMenuActionsExecutor(Supplier<Stage> ownerSupplier){
        this.ownerSupplier = ownerSupplier;
        this.openedFileProperty = new ReadOnlyObjectWrapper<>();
    }

    @Override
    public void openFile(ActionEvent event){

        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("AAF Font", "*.aaf"));
        Optional<File> file = Optional.ofNullable(fileChooser.showOpenDialog(ownerSupplier.get()));
        file.ifPresent(openedFileProperty::setValue);

    }

    public ReadOnlyObjectProperty<File> openedFileProperty(){
        return openedFileProperty.getReadOnlyProperty();
    }

}
