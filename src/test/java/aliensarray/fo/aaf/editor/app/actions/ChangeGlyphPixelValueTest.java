package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChangeGlyphPixelValueTest{

    @Test
    void testAction(){

        SymbolGlyph glyph = new SymbolGlyph(new SymbolDescription((short)10, (short)10));

        int testRow = 5;
        int testColumn = 9;
        byte originalValue = (byte)0;
        byte testValue = (byte)7;

        glyph.setValue(testRow, testColumn, originalValue);

        Action testActon = new ChangeGlyphPixelValue(glyph, testRow, testColumn, testValue);
        assertEquals(originalValue, glyph.getValue(testRow, testColumn));
        testActon.run();
        assertEquals(testValue, glyph.getValue(testRow, testColumn));
        testActon.undo();
        assertEquals(originalValue, glyph.getValue(testRow, testColumn));

    }

}