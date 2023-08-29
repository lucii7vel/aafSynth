package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;
import aliensarray.fo.aaf.editor.app.FileAccessor;

import java.util.concurrent.atomic.AtomicReference;

public class ChangeAafFileGlyphPixelValue implements Action{

    private final FileAccessor fileAccessor;
    private final int glyphIndex;
    private final int row;
    private final int column;
    private final AtomicReference<Byte> oldVal;
    private final AtomicReference<Byte> newVal;

    public ChangeAafFileGlyphPixelValue(FileAccessor fileAccessor, int glyphIndex, int row, int column, byte newVal){
        this.fileAccessor = fileAccessor;
        this.glyphIndex = glyphIndex;
        this.row = row;
        this.column = column;
        this.newVal = new AtomicReference<>(newVal);
        this.oldVal = new AtomicReference<>();
    }

    @Override
    public void run(){
        fileAccessor.modify(aaf -> {
            final SymbolGlyph glyph = aaf.getGlyphs().get(glyphIndex);
            oldVal.set(glyph.getValue(row, column));
            glyph.setValue(row, column, newVal.get());
        });
    }

    @Override
    public void undo(){
        newVal.set(oldVal.get());
        run();
    }

}
