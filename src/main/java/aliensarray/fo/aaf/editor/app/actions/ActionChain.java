package aliensarray.fo.aaf.editor.app.actions;

import java.util.Arrays;
import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;

public class ActionChain implements Action{

    private final Deque<Action> actions;

    public ActionChain(Action ...actions){
        this.actions = new LinkedBlockingDeque<>();
        this.actions.addAll(Arrays.asList(actions));
    }

    @Override
    public void run(){
        this.actions.forEach(Action::run);
    }

    @Override
    public void undo(){
        actions.descendingIterator().forEachRemaining(Action::undo);
    }
}
