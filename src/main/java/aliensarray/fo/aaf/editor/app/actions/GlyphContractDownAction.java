package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;

public class GlyphContractDownAction extends GlyphExtendAction{

    public GlyphContractDownAction(FileAccessor fileAccessor, int glyphIndex){
        super(fileAccessor, glyphIndex, SymbolGlyph::extendDown, -1);
    }

}
