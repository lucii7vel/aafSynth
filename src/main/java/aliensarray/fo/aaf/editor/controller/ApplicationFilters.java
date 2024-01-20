package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.controller.filters.IsActionsStackEmptyFilter;
import aliensarray.fo.aaf.editor.controller.filters.IsFileOpenedFilter;

import java.util.function.BooleanSupplier;

public class ApplicationFilters{

    private static ApplicationFilters instance;

    private final BooleanSupplier isFileOpenedFilter;
    private final BooleanSupplier isActionsStackEmptyFilter;

    private ApplicationFilters(){
        this.isFileOpenedFilter = new IsFileOpenedFilter();
        this.isActionsStackEmptyFilter = new IsActionsStackEmptyFilter();
    }

    public boolean isFileOpened(){
        return isFileOpenedFilter.getAsBoolean();
    }

    public boolean isActionsStackEmpty(){
        return isActionsStackEmptyFilter.getAsBoolean();
    }

    public static ApplicationFilters getInstance(){
        if(instance == null) instance = new ApplicationFilters();
        return instance;
    }

}
