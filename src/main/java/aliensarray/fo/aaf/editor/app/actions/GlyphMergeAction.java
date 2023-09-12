package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;
import aliensarray.fo.aaf.editor.util.GlyphMerger;

import java.util.concurrent.atomic.AtomicReference;

public class GlyphMergeAction implements Action{

    private final FileAccessor fileAccessor;
    private final short mergeDstIndex;
    private final SymbolGlyph src;
    private final AtomicReference<SymbolGlyph> glyphBackup;

    public GlyphMergeAction(FileAccessor fileAccessor, short mergeDstIndex, SymbolGlyph src){
        this.fileAccessor = fileAccessor;
        this.mergeDstIndex = mergeDstIndex;
        this.src = src;
        glyphBackup = new AtomicReference<>();
    }

    @Override
    public void run(){
        fileAccessor.modify(aaf -> {
            final SymbolGlyph glyph = aaf.getGlyphs().get(mergeDstIndex);
            glyphBackup.set(new SymbolGlyph(glyph));
            new GlyphMerger(glyph).merge(src);
        });
    }

    @Override
    public void undo(){
        fileAccessor.modify(aaf -> {
            final SymbolGlyph glyph = aaf.getGlyphs().get(mergeDstIndex);
            glyph.setHeight(0);
            glyph.setWidth(0);
            new GlyphMerger(glyph).merge(glyphBackup.get());
        });
    }

}
