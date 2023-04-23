package aliensarray.fo.aaf.editor.util;

import aliensarray.fo.aaf.SymbolGlyph;

/**
 * Merges two glyphs drawing one over another
 * @author lucii7vel
 */
public class GlyphMerger{

    private final SymbolGlyph dst;

    public GlyphMerger(SymbolGlyph dst){
        this.dst = dst;
    }

    /**
     * Draws pixel from src glyph on the top of dst glyph
     * @param src source glyph
     */
    public void merge(SymbolGlyph src){

        final int srcHeight = src.getHeight();
        final int srcWidth = src.getWidth();
        if(dst.getWidth() < srcWidth) dst.setWidth(srcWidth);
        if(dst.getHeight() < srcHeight) dst.setHeight(srcHeight);

        for(int i = 0; i < src.getHeight(); i++){
            for(int j = 0; j < src.getWidth(); j++){
                dst.setValue(i, j, src.getValue(i, j));
            }
        }

    }

}
