package aliensarray.fo.aaf.editor.control;

import aliensarray.fo.aaf.editor.control.format.IntegerTextFormatter;
import javafx.scene.control.TextField;

public class IntegerField extends TextField{

    public IntegerField(){
        super();
        super.setTextFormatter(new IntegerTextFormatter());
    }

    public IntegerField(String text){
        super(text);
        super.setTextFormatter(new IntegerTextFormatter());
    }

}
