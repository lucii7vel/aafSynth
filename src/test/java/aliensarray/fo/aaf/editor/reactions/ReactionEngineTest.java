package aliensarray.fo.aaf.editor.reactions;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class ReactionEngineTest{

    @Test
    void eventHandlingTest(){

        final String testValueA = "TEST VALUE A";
        final String testValueB = "TEST VALUE B";
        final AtomicReference<String> testTargetRefA = new AtomicReference<>();
        final AtomicReference<String> testTargetRefB = new AtomicReference<>();

        ReactionEngine.onEvent(TestEventA.class)
                .exec(event -> testTargetRefA.set(testValueA));

        ReactionEngine.onEvent(TestEventB.class)
                .exec(event -> testTargetRefB.set(testValueB));

        assertNull(testTargetRefA.get());
        assertNull(testTargetRefB.get());

        assertDoesNotThrow(new TestEventA()::throwEvent);
        assertDoesNotThrow(new TestEventB()::throwEvent);

        assertEquals(testValueA, testTargetRefA.get());
        assertEquals(testValueB, testTargetRefB.get());

    }

}