package aliensarray.fo.aaf.editor.control.format;

import javafx.scene.control.TextFormatter;

public class IntegerTextFormatter extends TextFormatter<Integer>{

    public IntegerTextFormatter(){
        super(new String2IntegerConverter(), 0, new IntegerFilter());
    }

}
