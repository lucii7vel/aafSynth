package aliensarray.fo.aaf.editor.reactions;

public abstract class Event{

    public final void throwEvent(){
        ReactionEngine.handleEvent(this);
    }

}
