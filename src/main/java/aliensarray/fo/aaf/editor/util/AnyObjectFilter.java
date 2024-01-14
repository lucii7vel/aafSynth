package aliensarray.fo.aaf.editor.util;

import java.util.Arrays;
import java.util.function.Predicate;

public class AnyObjectFilter{

    private AnyObjectFilter(){}

    public static<T> Predicate<T> of(T ...args){
        return t -> Arrays.asList(args).contains(t);
    }

}
