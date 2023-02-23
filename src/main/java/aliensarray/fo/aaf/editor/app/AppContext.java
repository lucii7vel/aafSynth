package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.AafScanner;

import java.io.File;
import java.io.IOException;

public class AppContext{

    private AppContext(){}

    private static File editingFileRaw;
    private static AafFile editingFile;

    public static AafFile getEditingFile(){
        return editingFile;
    }

    public static void setEditingFile(AafFile editingFile){
        AppContext.editingFile = editingFile;
    }

    public static File getEditingFileRaw(){
        return editingFileRaw;
    }

    public static void setEditingFileRaw(File editingFileRaw) throws IOException{
        AppContext.editingFileRaw = editingFileRaw;
        AppContext.setEditingFile(AafScanner.read(editingFileRaw));
    }

}
