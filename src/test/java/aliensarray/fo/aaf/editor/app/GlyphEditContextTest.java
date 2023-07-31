package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.editor.app.actions.Action;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GlyphEditContextTest{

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

        GlyphEditContext glyphEditContext = new GlyphEditContext();

        glyphEditContext.pushAction(firstAction);
        glyphEditContext.pushAction(secondAction);

        assertEquals(secondAction, glyphEditContext.popAction());
        assertEquals(firstAction, glyphEditContext.popAction());

        glyphEditContext.pushAction(firstAction);
        for(int i = 0; i < GlyphEditContext.ACTION_STACK_SIZE; i++){
            glyphEditContext.pushAction(new TestAction());
        }

        Action lastExtracted = null;
        for(int i = 0; i < GlyphEditContext.ACTION_STACK_SIZE; i++){
            lastExtracted = glyphEditContext.popAction();
        }
        assertNotEquals(firstAction, lastExtracted);

    }

    @Test
    void isActionsStackEmptyTest(){

        GlyphEditContext testContext = new GlyphEditContext();
        assertTrue(testContext.isActionsStackEmpty());
        testContext.pushAction(new TestAction());
        assertFalse(testContext.isActionsStackEmpty());

    }

}