package aliensarray.fo.aaf.editor.control;

import javafx.beans.property.SimpleObjectProperty;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PropertiesComparatorTest{

    private final static Random rand = new Random();
    private final static PropertiesComparator<Integer> testComparator = new PropertiesComparator<>(Integer::compareTo);

    @Test
    void nullCompareTest(){

        assertEquals(-1, testComparator.compare(new SimpleObjectProperty<>(null), new SimpleObjectProperty<>(0)));
        assertEquals(1, testComparator.compare(new SimpleObjectProperty<>(0), new SimpleObjectProperty<>(null)));
        assertEquals(0, testComparator.compare(new SimpleObjectProperty<>(null), new SimpleObjectProperty<>(null)));

    }

    @RepeatedTest(value = 100)
    void compareTest(){

        int a = rand.nextInt(1000);
        int b = rand.nextInt(1000);

        int expectedValue = Integer.compare(a, b);

        assertEquals(expectedValue, testComparator.compare(new SimpleObjectProperty<>(a), new SimpleObjectProperty<>(b)));
        assertEquals(expectedValue, testComparator.compare(a, new SimpleObjectProperty<>(b)));

    }

}