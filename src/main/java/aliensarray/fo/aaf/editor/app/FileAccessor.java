package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.AafScanner;
import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.event.FileModificationEvent;
import aliensarray.fo.aaf.editor.util.FileContentComparator;

import java.io.File;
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
    private final List<Consumer<Boolean>> onFileModifiedStateChangeConsumers;
    private final AtomicReference<Boolean> fileModifiedState;

    public FileAccessor(File originalFile) throws IOException, NoSuchAlgorithmException{
        this.originalFile = originalFile;
        this.aafFile = AafScanner.read(originalFile);
        this.fileContentComparator = new FileContentComparator(originalFile);
        this.onFileModifiedStateChangeConsumers = new LinkedList<>();
        this.fileModifiedState = new AtomicReference<>(fileContentComparator.isEqual(aafFile.getBytes()));
    }

    public void modify(Consumer<AafFile> modifyAction){
        modifyAction.accept(this.aafFile);
        final boolean isModified = !fileContentComparator.isEqual(aafFile.getBytes());
        if(isModified != Boolean.TRUE.equals(fileModifiedState.get())){
            fileModifiedState.set(isModified);
            onFileModifiedStateChangeConsumers.forEach(consumer -> consumer.accept(isModified));
        }
        new FileModificationEvent().throwEvent();
    }

    public void setOnFileModifiedStateChange(Consumer<Boolean> onFileModifiedStateChange){
        this.onFileModifiedStateChangeConsumers.add(onFileModifiedStateChange);
    }

    public boolean isModified(){
        return fileModifiedState.get();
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

    public byte[] getBytes(){
        return aafFile.getBytes();
    }

}
