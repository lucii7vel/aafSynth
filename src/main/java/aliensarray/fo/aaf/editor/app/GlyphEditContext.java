package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.AafScanner;
import aliensarray.fo.aaf.editor.app.actions.EditGlyphAction;
import aliensarray.fo.aaf.editor.reactions.Event;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Deque;
import java.util.Optional;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Supplier;

public class GlyphEditContext{

    public static final int ACTION_STACK_SIZE = 32;

    private final Deque<EditGlyphAction> actionStack;
    private File editingFileRaw;
    private AafFile editingFile;

    private int glyphIndex;

    public GlyphEditContext(){
        actionStack = new ConcurrentLinkedDeque<>();
        glyphIndex = -1;
    }

    private FileAccessor fileAccessor;

    public void setEditingFileRaw(File editingFileRaw) throws IOException{
        this.editingFileRaw = editingFileRaw;
        this.editingFile = AafScanner.read(editingFileRaw);
        try{
            this.fileAccessor = new FileAccessor(editingFileRaw);
        }catch(NoSuchAlgorithmException e){
            e.printStackTrace();
        }
    }

    public FileAccessor getFileAccessor(){
        return this.fileAccessor;
    }

    public void pushAction(EditGlyphAction action){
        if(actionStack.size() == ACTION_STACK_SIZE) actionStack.removeLast();
        actionStack.push(action);
    }

    public EditGlyphAction popAction(){
        return actionStack.pop();
    }

    public void executeAction(EditGlyphAction action){
        this.executeAction(action, null);
    }

    public void executeAction(EditGlyphAction action, Supplier<Event> eventSupplier){
        this.pushAction(action);
        action.run();
        Optional.ofNullable(eventSupplier).map(Supplier::get)
                .ifPresent(Event::throwEvent);
    }

    public boolean isActionsStackEmpty(){
        return actionStack.isEmpty();
    }

    public void setGlyphIndex(int glyphIndex){
        this.glyphIndex = glyphIndex;
    }

    public int getGlyphIndex(){
        return glyphIndex;
    }

}
