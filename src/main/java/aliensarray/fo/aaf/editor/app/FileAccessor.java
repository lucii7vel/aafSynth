package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.AafScanner;
import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.event.FileModificationEvent;
import aliensarray.fo.aaf.editor.util.FileContentComparator;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

public class FileAccessor{

    private final File originalFile;
    private final AafFile aafFile;
    private final FileContentComparator fileContentComparator;

    public FileAccessor(File originalFile) throws IOException, NoSuchAlgorithmException{
        this.originalFile = originalFile;
        this.aafFile = AafScanner.read(originalFile);
        this.fileContentComparator = new FileContentComparator(originalFile);
    }

    public void modify(Consumer<AafFile> modifyAction){
        modifyAction.accept(this.aafFile);
        new FileModificationEvent().throwEvent();
    }

    public boolean isModified(){
        return !fileContentComparator.isEqual(aafFile.getBytes());
    }

    public String getFileName(){
        return originalFile.getName();
    }

    public String getFileNameWithModifiedMarker(){
        return String.format("%s%s", isModified() ? "*" : "", originalFile.getName());
    }

    public SymbolGlyph getGlyph(int index){
        return new SymbolGlyph(aafFile.getGlyphs().get(index));
    }

    public File getOriginalFile(){
        return this.originalFile;
    }

    public void save() throws IOException{
        try(FileOutputStream fileOs = new FileOutputStream(originalFile)){
            fileOs.write(this.getBytes());
            fileContentComparator.update();
        }
    }

    public byte[] getBytes(){
        return aafFile.getBytes();
    }

}
