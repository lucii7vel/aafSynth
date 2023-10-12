package aliensarray.fo.aaf.editor.app.actions;

import org.junit.jupiter.api.Test;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class ActionChainTest{

    private final List<Integer> testContainer = new LinkedList<>();

    class TestAction implements Action{

        private final int seed;
        private int undoIndex = -1;

        public TestAction(int seed){
            this.seed = seed;
        }

        @Override
        public void undo(){
            testContainer.remove(undoIndex);
        }

        @Override
        public void run(){
            testContainer.add(seed);
            undoIndex = testContainer.size() - 1;
        }

    }

    @Test
    void testAction(){

        final int testChainSize = 4;

        Optional<Action> chain = IntStream.range(0, testChainSize)
                .mapToObj(TestAction::new)
                .map(Action.class::cast)
                .reduce(ActionChain::new);

        assertFalse(chain.isEmpty());

        chain.get().run();

        assertEquals(testChainSize, testContainer.size());
        assertDoesNotThrow(chain.get()::undo);
        assertTrue(testContainer.isEmpty());

    }

}