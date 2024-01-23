package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;

public class GlyphContractLeftAction extends GlyphExtendAction{

    public GlyphContractLeftAction(FileAccessor fileAccessor, int glyphIndex){
        super(fileAccessor, glyphIndex, SymbolGlyph::extendLeft, -1);
    }

}
