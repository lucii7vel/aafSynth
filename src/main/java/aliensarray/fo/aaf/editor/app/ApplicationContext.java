package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.editor.app.actions.Action;

import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;

public class ApplicationContext{

    public static final int ACTION_STACK_SIZE = 32;

    private static GlyphEditContext workingGlyphContext;
    private static final Deque<Action> actionStack;
    static{
        actionStack = new ConcurrentLinkedDeque<>();
    }

    private ApplicationContext(){}


    public static GlyphEditContext getGlyphEditContext(){
        return workingGlyphContext;
    }

    public static void setWorkingGlyphContext(GlyphEditContext glyphEditContext){
        ApplicationContext.workingGlyphContext = glyphEditContext;
    }

    public static void pushAction(Action action){
        if(actionStack.size() == ACTION_STACK_SIZE) actionStack.removeLast();
        actionStack.push(action);
    }

    public static Action popAction(){
        return actionStack.pop();
    }

}
