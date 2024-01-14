package aliensarray.fo.aaf.editor.util;

import org.junit.jupiter.api.Test;

import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnyObjectFilterTest{

    @Test
    void filterTest(){

        Predicate<String> filterA = AnyObjectFilter.of("1", "2", "3", "4", "5", "6");

        assertTrue(filterA.test("1"));
        assertTrue(filterA.test("5"));
        assertFalse(filterA.test("12"));
        assertTrue(filterA.test("6"));
        assertFalse(filterA.test("a"));

    }

}