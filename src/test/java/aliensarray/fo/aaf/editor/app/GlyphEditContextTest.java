package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.editor.app.actions.Action;
import aliensarray.lucii7vel.listen2j.Event;
import aliensarray.lucii7vel.listen2j.ReactionEngine;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class GlyphEditContextTest{

    static class TestAction implements Action{

        private boolean executed = false;

        @Override
        public void undo(){
            executed = false;
        }

        @Override
        public void run(){
            executed = true;
        }

        public boolean isExecuted(){
            return executed;
        }

    }

    static class TestEvent extends Event{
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

    @Test
    void execActionWithEventThrowTest(){

        final AtomicBoolean eventIsThrown = new AtomicBoolean(false);
        final TestAction testAction = new TestAction();

        GlyphEditContext context = new GlyphEditContext();
        ReactionEngine.onEvent(TestEvent.class).exec(event -> eventIsThrown.set(true));
        context.executeAction(testAction, TestEvent::new);
        assertTrue(testAction.isExecuted());
        assertTrue(eventIsThrown.get());

    }

}