package aliensarray.fo.aaf.editor.controller;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Controller for /fxml/copy_controls_pane.fxml
 * @author lucii7vel
 */
public class CopyControlsPaneController<T>{

    @FXML private ImageView copyPreview;

    @FXML private Button copyButton;
    @FXML private Button pasteButton;

    private final ObjectProperty<T> copiedProperty;

    private Supplier<T> copySource;
    private Consumer<T> onPasteAction;
    private Function<T, Image> previewFactory;

    public CopyControlsPaneController(){
        this.copiedProperty = new SimpleObjectProperty<>();
    }

    @FXML
    private void initialize(){

        this.copyButton.setOnAction(event -> {
            event.consume();
            Optional.ofNullable(copySource)
                    .map(Supplier::get)
                    .ifPresent(copiedProperty::set);
        });

        this.pasteButton.setOnAction(event -> {
            event.consume();
            Optional.ofNullable(copiedProperty.get())
                    .ifPresent(copied ->
                            Optional.ofNullable(onPasteAction)
                                    .ifPresent(onPaste -> onPaste.accept(copied))
                    );
        });

        //set preview when something copied
        copiedProperty.addListener((obs, oldVal, newVal) -> {
            if(newVal != null) Optional.ofNullable(previewFactory)
                    .map(factory -> factory.apply(newVal))
                    .ifPresent(copyPreview::setImage);
        });

    }

    public void setCopySource(Supplier<T> copySource){
        this.copySource = copySource;
    }

    public void setOnPaste(Consumer<T> onPasteAction){
        this.onPasteAction = onPasteAction;
    }

    public void setPreviewFactory(Function<T, Image> previewFactory){
        this.previewFactory = previewFactory;
    }

}
