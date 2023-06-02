package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.ImageGenerator;
import javafx.scene.image.Image;

import java.util.Optional;
import java.util.function.Consumer;

public class GenerateNewGlyphImage implements Action{

    private final AafFile targetFile;
    private final int targetGlyphIndex;
    private final Consumer<Image> generatedImageConsumer;

    public GenerateNewGlyphImage(AafFile targetFile, int targetGlyphIndex, Consumer<Image> generatedImageConsumer){
        this.targetFile = targetFile;
        this.targetGlyphIndex = targetGlyphIndex;
        this.generatedImageConsumer = generatedImageConsumer;
    }

    @Override
    public void run() {

        Optional<AafFile> editFile = Optional.ofNullable(targetFile);
        editFile.ifPresent(aaf -> {

            SymbolDescription desc = aaf.getDescriptions().get(targetGlyphIndex);
            SymbolGlyph glyph = aaf.getGlyphs().get(targetGlyphIndex);

            Image image = ImageGenerator.get(desc, glyph);
            generatedImageConsumer.accept(image);

        });

    }

}
