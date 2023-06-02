package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;
import javafx.scene.image.Image;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
class GenerateNewGlyphImageTest {

    @Mock
    AafFile testFile;

    final SymbolDescription testDescription = new SymbolDescription((short)5, (short)5);
    final SymbolGlyph testGlyph = new SymbolGlyph(testDescription);

    @Test
    void actionTest(){

        Mockito.when(testFile.getGlyphs()).thenReturn(List.of(testGlyph));
        Mockito.when(testFile.getDescriptions()).thenReturn(List.of(testDescription));

        AtomicReference<Image> imgContainer = new AtomicReference<>();
        GenerateNewGlyphImage generateNewGlyphImage = new GenerateNewGlyphImage(
                testFile,
                0,
                imgContainer::set
        );

        assertDoesNotThrow(generateNewGlyphImage::run);
        assertNotNull(imgContainer.get());

        assertDoesNotThrow(new GenerateNewGlyphImage(null, 0, null)::run);

    }

}