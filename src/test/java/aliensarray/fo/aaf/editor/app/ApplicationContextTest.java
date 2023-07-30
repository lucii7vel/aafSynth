package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.editor.app.actions.Action;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class ApplicationContextTest{

    static class TestAction implements Action{

        @Override
        public void undo(){
            //do nothing
        }

        @Override
        public void run(){
            //do nothing
        }
    }

    @Test
    void actionStackTest(){

        Action firstAction = new TestAction();
        Action secondAction = new TestAction();

        ApplicationContext.pushAction(firstAction);
        ApplicationContext.pushAction(secondAction);

        assertEquals(secondAction, ApplicationContext.popAction());
        assertEquals(firstAction, ApplicationContext.popAction());

        ApplicationContext.pushAction(firstAction);
        for(int i = 0; i < ApplicationContext.ACTION_STACK_SIZE; i++){
            ApplicationContext.pushAction(new TestAction());
        }

        Action lastExtracted = null;
        for(int i = 0; i < ApplicationContext.ACTION_STACK_SIZE; i++){
            lastExtracted = ApplicationContext.popAction();
        }
        assertNotEquals(firstAction, lastExtracted);

    }

}