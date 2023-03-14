package aliensarray.fo.aaf.editor.control;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.TextFormatter;

//bind property values one-directional without blocking target property's set methods
public class PropertyValueLightBinder<T> implements ChangeListener<T>{

    private final ObjectProperty<T> targetProperty;

    public PropertyValueLightBinder(ObjectProperty<T> targetProperty){
        this.targetProperty = targetProperty;
    }

    public PropertyValueLightBinder(StringProperty targetProperty, TextFormatter<T> formatter){
        this.targetProperty = new SimpleObjectProperty<>();
        this.targetProperty.addListener((obs, oldVal, newVal) -> {
            if(newVal == null) targetProperty.set("");
            else targetProperty.set(formatter.getValueConverter().toString(newVal));
        });
    }

    @Override
    public void changed(ObservableValue<? extends T> observable, T oldValue, T newValue){
        targetProperty.set(newValue);
    }

}
