package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;

import java.util.function.BiConsumer;

public abstract class GlyphExtendAction implements Action{

    protected final FileAccessor fileAccessor;
    protected final int glyphIndex;
    protected final BiConsumer<SymbolGlyph, Integer> extendFunction;

    protected GlyphExtendAction(FileAccessor fileAccessor, int glyphIndex, BiConsumer<SymbolGlyph, Integer> extendFunction){
        this.fileAccessor = fileAccessor;
        this.glyphIndex = glyphIndex;
        this.extendFunction = extendFunction;
    }

    @Override
    public void run(){
        fileAccessor.modify(aaf -> extendFunction.accept(aaf.getGlyphs().get(glyphIndex), 1));
    }

    @Override
    public void undo(){
        fileAccessor.modify(aaf -> extendFunction.accept(aaf.getGlyphs().get(glyphIndex), -1));
    }

}
