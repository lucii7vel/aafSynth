package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.data.ColorPalette;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ImageGenerator{

    private ImageGenerator(){}

    public static WritableImage get(SymbolGlyph glyph){

        SymbolDescription desc = glyph.getDescription();

        if(desc.getWidth() < 1 || desc.getHeight() < 1) return null;

        WritableImage writableImage = new WritableImage(desc.getWidth(), desc.getHeight());
        List<Color> colorPalette = ColorPalette.getAvailableColors();
        PixelWriter pixelWriter = writableImage.getPixelWriter();

        final AtomicInteger offset = new AtomicInteger(0);
        for(byte colorByte : glyph.getBytes()){
                pixelWriter.setColor(
                        offset.get()%desc.getWidth(),
                        offset.getAndIncrement()/desc.getWidth(),
                        colorPalette.get(colorByte));
        }

        return writableImage;

    }

}
