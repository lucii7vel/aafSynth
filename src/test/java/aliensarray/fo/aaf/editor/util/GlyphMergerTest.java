package aliensarray.fo.aaf.editor.util;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.junit.GlyphRandomizer;
import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.*;

class GlyphMergerTest{

    @RepeatedTest(25)
    void testMerge(){

        final GlyphRandomizer srcRandomizer = new GlyphRandomizer();
        final SymbolGlyph src = srcRandomizer.next();
        final GlyphRandomizer dstRandomizer = new GlyphRandomizer();
        final SymbolGlyph dst = dstRandomizer.next();

        GlyphMerger merger = new GlyphMerger(dst);
        merger.merge(src);

        for(int i = 0; i < dst.getHeight(); i++){
            for(int j = 0; j < dst.getWidth(); j++){
                if(i < src.getHeight() && j < src.getWidth()) assertEquals(src.getValue(i, j), dst.getValue(i, j));
                else if(i < dstRandomizer.getHeight() && j < dstRandomizer.getWidth()) assertEquals(dstRandomizer.getValue(i, j), dst.getValue(i, j));
            }
        }

    }

}