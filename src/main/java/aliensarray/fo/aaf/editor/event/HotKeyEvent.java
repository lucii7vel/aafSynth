package aliensarray.fo.aaf.editor.event;

import aliensarray.lucii7vel.listen2j.Event;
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
