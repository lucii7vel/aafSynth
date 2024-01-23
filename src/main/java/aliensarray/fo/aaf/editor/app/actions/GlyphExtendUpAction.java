package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;

public class GlyphExtendUpAction extends GlyphExtendAction{

    public GlyphExtendUpAction(FileAccessor fileAccessor, int glyphIndex){
        super(fileAccessor, glyphIndex, SymbolGlyph::extendUp, 1);
    }

}
