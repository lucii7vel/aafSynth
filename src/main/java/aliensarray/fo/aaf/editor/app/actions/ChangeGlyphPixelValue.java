package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolGlyph;

/**
 * @deprecated use actions with file accessor instead
 */
@Deprecated(forRemoval = false)
public class ChangeGlyphPixelValue implements Action{

    private final SymbolGlyph glyph;
    private final int row;
    private final int column;
    private final byte newVal;
    private byte oldValue;

    public ChangeGlyphPixelValue(SymbolGlyph glyph, int row, int column, byte newVal){
        this.glyph = glyph;
        this.row = row;
        this.column = column;
        this.newVal = newVal;
    }

    @Override
    public void run(){
        this.oldValue = glyph.getValue(row, column);
        glyph.setValue(row, column, newVal);
    }

    @Override
    public void undo(){
        glyph.setValue(row, column, oldValue);
    }

}
