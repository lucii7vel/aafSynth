package aliensarray.fo.aaf.editor.control;

import javafx.beans.property.ObjectProperty;

import java.util.Comparator;

public class PropertiesComparator<T> implements Comparator<ObjectProperty<T>>{

    private final Comparator<T> subtypeComparator;

    public PropertiesComparator(Comparator<T> subtypeComparator){
        this.subtypeComparator = subtypeComparator;
    }

    @Override
    public int compare(ObjectProperty<T> a, ObjectProperty<T> b){

        if(a.get() == null && b.get() == null) return 0;

        if(a.get() == null || b.get() == null){
            return a.get() == null ? -1 : 1;
        }

        return subtypeComparator.compare(a.get(), b.get());

    }

}
