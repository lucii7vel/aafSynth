package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.AafScanner;

import java.io.File;
import java.io.IOException;

public class GlyphEditContext{

    private File editingFileRaw;
    private AafFile editingFile;

    public AafFile getEditingFile(){
        return editingFile;
    }

    public File getEditingFileRaw(){
        return editingFileRaw;
    }

    public void setEditingFileRaw(File editingFileRaw) throws IOException{
        this.editingFileRaw = editingFileRaw;
        this.editingFile = AafScanner.read(editingFileRaw);
    }

}
