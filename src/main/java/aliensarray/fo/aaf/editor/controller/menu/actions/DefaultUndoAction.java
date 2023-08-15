package aliensarray.fo.aaf.editor.controller.menu.actions;

import aliensarray.fo.aaf.editor.app.ApplicationContext;
import aliensarray.fo.aaf.editor.app.actions.EditGlyphAction;
import aliensarray.fo.aaf.editor.app.event.GlyphUpdateEvent;
import javafx.event.ActionEvent;

import java.util.function.Consumer;

public class DefaultUndoAction implements Consumer<ActionEvent>{

    @Override
    public void accept(ActionEvent actionEvent){
        EditGlyphAction action = ApplicationContext.getGlyphEditContext().popAction();
        action.undo();
        new GlyphUpdateEvent(action.getGlyphIndex()).throwEvent();
        actionEvent.consume();
    }

}
