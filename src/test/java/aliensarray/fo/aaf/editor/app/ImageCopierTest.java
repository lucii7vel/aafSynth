package aliensarray.fo.aaf.editor.app;

import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.RepeatedTest;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ImageCopierTest{

    private static final Color DEFAULT_TEST_COLOR = Color.BLACK;
    private static final int TEST_IMAGE_W = 128;
    private static final int TEST_IMAGE_H = 128;

    private static final Random random = new Random();

    @RepeatedTest(value = 100)
    void copyTest(){

        WritableImage testSrc = generateRandomImage();

        WritableImage testCopy = ImageCopier.copy(
                testSrc,
                TEST_IMAGE_W + random.nextInt(100) - 50,
                TEST_IMAGE_H + random.nextInt(100) - 50,
                DEFAULT_TEST_COLOR
        );

        PixelReader testReader = testCopy.getPixelReader();
        PixelReader srcReader = testSrc.getPixelReader();

        for(int i = 0; i < testCopy.getWidth(); i++){
            for(int j = 0; j < testCopy.getHeight(); j++){
                if(i < testSrc.getWidth() && j < testSrc.getHeight()) assertEquals(srcReader.getColor(i, j), testReader.getColor(i, j));
                else assertEquals(DEFAULT_TEST_COLOR, testReader.getColor(i, j));
            }
        }

    }

    private WritableImage generateRandomImage(){

        WritableImage generated = new WritableImage(TEST_IMAGE_W, TEST_IMAGE_H);
        PixelWriter pWriter = generated.getPixelWriter();

        for(int i = 0; i < TEST_IMAGE_W; i++){
            for(int j = 0; j < TEST_IMAGE_H; j++){
                pWriter.setColor(i, j, Color.rgb(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            }
        }

        return generated;

    }

}