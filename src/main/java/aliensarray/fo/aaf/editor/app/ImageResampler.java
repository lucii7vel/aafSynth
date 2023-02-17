package aliensarray.fo.aaf.editor.app;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;

public class ImageResampler{

    private ImageResampler(){}

    public static WritableImage resample(Image image, float scale){

        int newWidth = (int)Math.round(image.getWidth()*scale);
        int newHeight = (int)Math.round(image.getHeight()*scale);

        WritableImage resampled = new WritableImage(newWidth, newHeight);
        PixelReader sourcePixelReader = image.getPixelReader();
        PixelWriter pixelWriter = resampled.getPixelWriter();

        for(int y = 0; y < newHeight; y++){
            for(int x = 0; x < newWidth; x++){
                pixelWriter.setArgb(x, y, sourcePixelReader.getArgb((int)(x/scale), (int)(y/scale)));
            }
        }

        return resampled;

    }

}
