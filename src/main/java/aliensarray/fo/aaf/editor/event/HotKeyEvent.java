package aliensarray.fo.aaf.editor.event;

import aliensarray.fo.aaf.editor.reactions.Event;
import javafx.scene.input.KeyEvent;

public class HotKeyEvent extends Event{

    private final KeyEvent keyEvent;

    public HotKeyEvent(KeyEvent keyEvent){
        this.keyEvent = keyEvent;
    }

    public KeyEvent getKeyEvent(){
        return keyEvent;
    }

}
