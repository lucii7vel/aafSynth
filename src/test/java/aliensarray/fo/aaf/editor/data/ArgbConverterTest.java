package aliensarray.fo.aaf.editor.data;

import javafx.scene.paint.Color;
import org.junit.jupiter.api.RepeatedTest;

import java.util.Random;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArgbConverterTest{

    private final static Random random =  new Random();

    @RepeatedTest(value = 200)
    void argb(){

        Integer[] testValues = IntStream.range(0, 4).boxed()
                .map(i -> random.nextInt(256))
                .toArray(Integer[]::new);

        Color testRgbColor = Color.rgb(testValues[0], testValues[1], testValues[2], (double)testValues[3]/255d);

        assertEquals(
                (testValues[3] << 24) + (testValues[0] << 16) + (testValues[1] << 8) + testValues[2],
                ArgbConverter.argb(testRgbColor)
        );

    }

}