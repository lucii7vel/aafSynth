package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.control.IntegerField;
import javafx.beans.property.ObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TextFormatter;

import java.util.stream.Stream;

public class SymbolDescOptionsController{

    @FXML private IntegerField widthField;
    @FXML private IntegerField heightField;

    private TextFormatter<Integer> widthFieldFormatter;
    private TextFormatter<Integer> heightFieldFormatter;

    @FXML @SuppressWarnings("unchecked")
    private void initialize(){
        this.widthFieldFormatter = (TextFormatter<Integer>) widthField.getTextFormatter();
        this.heightFieldFormatter = (TextFormatter<Integer>) heightField.getTextFormatter();
    }

    public ObjectProperty<Integer> widthProperty(){
        return widthFieldFormatter.valueProperty();
    }

    public ObjectProperty<Integer> heightProperty(){
        return heightFieldFormatter.valueProperty();
    }

    public void disableControls(boolean disable){
        Stream.of(
                widthField,
                heightField
        ).forEach(control -> control.setDisable(disable));
    }

}
