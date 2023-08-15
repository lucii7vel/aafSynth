package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.AafScanner;
import aliensarray.fo.aaf.editor.app.actions.Action;
import aliensarray.fo.aaf.editor.app.actions.EditGlyphAction;
import aliensarray.lucii7vel.listen2j.Event;

import java.io.File;
import java.io.IOException;
import java.util.Deque;
import java.util.Optional;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Supplier;

public class GlyphEditContext{

    public static final int ACTION_STACK_SIZE = 32;

    private final Deque<EditGlyphAction> actionStack;

    private File editingFileRaw;
    private AafFile editingFile;

    public GlyphEditContext(){
        actionStack = new ConcurrentLinkedDeque<>();
    }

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

}
