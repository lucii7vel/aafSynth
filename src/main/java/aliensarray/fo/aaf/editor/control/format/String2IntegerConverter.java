package aliensarray.fo.aaf.editor.control.format;

import javafx.util.StringConverter;

public class String2IntegerConverter extends StringConverter<Integer>{

    @Override
    public String toString(Integer object){
        return String.valueOf(object);
    }

    @Override
    public Integer fromString(String string){
        return Integer.parseInt(string);
    }

}
