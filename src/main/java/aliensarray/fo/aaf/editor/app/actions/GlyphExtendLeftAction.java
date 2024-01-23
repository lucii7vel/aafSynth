package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;

public class GlyphExtendLeftAction extends GlyphExtendAction{

    public GlyphExtendLeftAction(FileAccessor fileAccessor, int glyphIndex){
        super(fileAccessor, glyphIndex, SymbolGlyph::extendLeft, 1);
    }

}
