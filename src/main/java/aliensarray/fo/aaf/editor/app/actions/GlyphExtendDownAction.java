package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;

public class GlyphExtendDownAction extends GlyphExtendAction{

    public GlyphExtendDownAction(FileAccessor fileAccessor, int glyphIndex){
        super(fileAccessor, glyphIndex, SymbolGlyph::extendDown, 1);
    }

}
