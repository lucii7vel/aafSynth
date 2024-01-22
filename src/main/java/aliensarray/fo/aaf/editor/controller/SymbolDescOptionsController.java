package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.control.IntegerField;
import aliensarray.fo.aaf.editor.control.PropertyValueLightBinder;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextFormatter;

import java.util.stream.Stream;

public class SymbolDescOptionsController{

    @FXML private IntegerField widthField;
    @FXML private IntegerField heightField;

    @FXML private Button extendSizeLeftwardsButton;
    @FXML private Button extendSizeRightwardsButton;
    @FXML private Button extendSizeUpwardsButton;
    @FXML private Button extendSizeDownwardsButton;

    @FXML private Button applyButton;

    private TextFormatter<Integer> widthFieldFormatter;
    private TextFormatter<Integer> heightFieldFormatter;

    private final ReadOnlyObjectWrapper<Integer> widthProperty;
    private final ReadOnlyObjectWrapper<Integer> heightProperty;

    private final BooleanProperty widthChanged;
    private final BooleanProperty heightChanged;
    public SymbolDescOptionsController(){
        this.widthProperty = new ReadOnlyObjectWrapper<>();
        this.heightProperty = new ReadOnlyObjectWrapper<>();
        this.widthChanged = new SimpleBooleanProperty(false);
        this.heightChanged = new SimpleBooleanProperty(false);
    }

    @FXML @SuppressWarnings("unchecked")
    private void initialize(){
        this.widthFieldFormatter = (TextFormatter<Integer>) widthField.getTextFormatter();
        this.heightFieldFormatter = (TextFormatter<Integer>) heightField.getTextFormatter();

        this.widthProperty.addListener(new PropertyValueLightBinder<>(widthFieldFormatter.valueProperty()));
        this.heightProperty.addListener(new PropertyValueLightBinder<>(heightFieldFormatter.valueProperty()));

        this.widthField.textProperty().addListener((obs, oldVal, newVal) ->
                widthChanged.set(newVal != null
                        && !newVal.isEmpty()
                        && !this.widthFieldFormatter.getValueConverter().fromString(newVal).equals(widthProperty.get()))
        );

        this.heightField.textProperty().addListener((obs, oldVal, newVal) ->
                heightChanged.set(newVal != null
                        && !newVal.isEmpty()
                        && !this.heightFieldFormatter.getValueConverter().fromString(newVal).equals(heightProperty.get()))
        );

        this.widthFieldFormatter.valueProperty().addListener((obs, oldVal, newVal) ->
                widthChanged.set(newVal !=null && !newVal.equals(widthProperty.get()))
        );

        this.heightFieldFormatter.valueProperty().addListener((obs, oldVal, newVal) ->
                heightChanged.set(newVal != null && !newVal.equals(heightProperty.get()))
        );

        this.widthChanged.addListener((obs, oldVal, newVal) ->
                applyButton.setDisable(!newVal && !heightChanged.get())
        );

        this.heightChanged.addListener((obs, oldVal, newVal) ->
                applyButton.setDisable(!newVal && !widthChanged.get())
        );

        this.applyButton.setOnAction(event -> {
            this.widthProperty.set(this.widthFieldFormatter.getValue());
            this.heightProperty.set(this.heightFieldFormatter.getValue());
        });

    }

    public void setWidth(int width){
        this.widthProperty.set(width);
    }

    public void setHeight(int height){
        this.heightProperty.set(height);
    }

    public ReadOnlyObjectProperty<Integer> widthProperty(){
        return widthProperty.getReadOnlyProperty();
    }

    public ReadOnlyObjectProperty<Integer> heightProperty(){
        return heightProperty.getReadOnlyProperty();
    }

    public void onLeftClick(EventHandler<ActionEvent> handler){
        extendSizeLeftwardsButton.setOnAction(handler);
    }

    public void onRightClick(EventHandler<ActionEvent> handler){
        extendSizeRightwardsButton.setOnAction(handler);
    }

    public void onUpClick(EventHandler<ActionEvent> handler){
        extendSizeUpwardsButton.setOnAction(handler);
    }

    public void onDownClick(EventHandler<ActionEvent> handler){
        extendSizeDownwardsButton.setOnAction(handler);
    }

    public void disableControls(boolean disable){
        Stream.of(
                widthField,
                heightField,
                extendSizeLeftwardsButton,
                extendSizeDownwardsButton,
                extendSizeRightwardsButton,
                extendSizeUpwardsButton
        ).forEach(control -> control.setDisable(disable));
    }

}
