package aliensarray.fo.aaf.editor.app;

import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

public class ImageCopier{

    private ImageCopier(){}

    public static WritableImage copy(WritableImage src, int width, int height, Color defaultColor){

        WritableImage copy = new WritableImage(width, height);
        PixelWriter writer = copy.getPixelWriter();
        PixelReader srcReader = src.getPixelReader();

        for(int i = 0; i < width; i++){
            for(int j = 0; j < height; j++){
                writer.setColor(i, j, i < src.getWidth() && j < src.getHeight() ? srcReader.getColor(i, j) : defaultColor);
            }
        }

        return copy;

    }

}
