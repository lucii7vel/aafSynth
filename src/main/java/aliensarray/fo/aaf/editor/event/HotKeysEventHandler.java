package aliensarray.fo.aaf.editor.event;

import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;

public class HotKeysEventHandler implements EventHandler<KeyEvent>{

    @Override
    public void handle(KeyEvent keyEvent){
        new HotKeyEvent(keyEvent).throwEvent();
    }

}
