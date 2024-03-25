package aliensarray.fo.aaf.editor.reactions;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class EventHandlerTest{

    @Test
    void handleTest(){

        EventHandler<TestEventA> handler =  new EventHandler<>(TestEventA.class);

        final AtomicReference<String> eventTargetRef = new AtomicReference<>();
        final String testValue = "TEST VALUE";

        final TestEventA testEventA = new TestEventA();
        final TestEventB testEventB = new TestEventB();

        assertThrows(IllegalStateException.class, () -> handler.handle(testEventA));
        handler.exec(event -> eventTargetRef.set(testValue));
        assertDoesNotThrow(() -> handler.handle(new TestEventA()));
        assertEquals(testValue, eventTargetRef.get());
        assertThrows(IllegalArgumentException.class, () -> handler.handle(testEventB));


    }

}