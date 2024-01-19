package aliensarray.fo.aaf.editor.util;

import aliensarray.fo.aaf.SymbolGlyph;

public class GlyphInverter{

    private final SymbolGlyph target;

    public GlyphInverter(SymbolGlyph target){
        this.target = target;
    }

    public void invertHorizontally(){

        SymbolGlyph src = new SymbolGlyph(target);

        for(int i = 0; i < target.getHeight(); i++){
            for(int j = 0; j < target.getWidth(); j++){
                target.setValue(i, target.getWidth() - 1 - j, src.getValue(i, j));
            }
        }

    }

    public void invertVertically(){

        SymbolGlyph src = new SymbolGlyph(target);

        for(int i = 0; i < target.getHeight(); i++){
            for(int j = 0; j < target.getWidth(); j++){
                target.setValue(target.getHeight() - 1 - i, j, src.getValue(i, j));
            }
        }

    }
}