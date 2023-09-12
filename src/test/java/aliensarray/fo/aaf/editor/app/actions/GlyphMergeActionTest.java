package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.AafFile;
import aliensarray.fo.aaf.AafScanner;
import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;
import aliensarray.fo.aaf.junit.GlyphRandomizer;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GlyphMergeActionTest{

    @Test
    void actionTest() throws IOException, NoSuchAlgorithmException{

        URL testFile = this.getClass().getResource("/FONT2.AAF");
        assert testFile != null;

        FileAccessor accessor = new FileAccessor(new File(testFile.getFile()));

        GlyphRandomizer glyphRandomizer = new GlyphRandomizer();
        SymbolGlyph a = glyphRandomizer.next();
        final SymbolGlyph originalGlyph = accessor.getGlyph(0);
        GlyphMergeAction mergeAction = new GlyphMergeAction(accessor, (short)0, a);

        mergeAction.run();

        SymbolGlyph result = accessor.getGlyph(0);
        assertTrue(result.getHeight() >= a.getHeight());
        assertTrue(result.getWidth() >= a.getWidth());
        for(int i = 0; i < a.getHeight(); i++){
            for(int j = 0; j < a.getWidth(); j++){
                assertEquals(a.getValue(i, j), accessor.getGlyph(0).getValue(i, j));
            }
        }

        mergeAction.undo();
        assertEquals(originalGlyph, accessor.getGlyph(0));

    }

}