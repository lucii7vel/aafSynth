package aliensarray.fo.aaf.editor.util;

import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class GlyphInverterTest{

    private SymbolGlyph target;
    private GlyphInverter inverter;

    @BeforeEach
    void setUp() {
        target = new SymbolGlyph(new SymbolDescription((short)4, (short)3));
        target.setValue(0, 0, (byte)1);
        target.setValue(0, 1, (byte)2);
        target.setValue(0, 2, (byte)3);
        target.setValue(0, 3, (byte)4);
        target.setValue(1, 0, (byte)5);
        target.setValue(1, 1, (byte)6);
        target.setValue(1, 2, (byte)7);
        target.setValue(1, 3, (byte)8);
        target.setValue(2, 0, (byte)9);
        target.setValue(2, 1, (byte)10);
        target.setValue(2, 2, (byte)11);
        target.setValue(2, 3, (byte)12);
        inverter = new GlyphInverter(target);
    }

    private byte[] getRow(int index, SymbolGlyph glyph){
        byte[] row = new byte[glyph.getWidth()];
        for(int i = 0; i < glyph.getWidth(); i++){
            row[i] = glyph.getValue(index, i);
        }
        return row;
    }

    @Test
    void testInvertHorizontally() {
        inverter.invertHorizontally();
        assertArrayEquals(new byte[]{4, 3, 2, 1}, getRow(0, target));
        assertArrayEquals(new byte[]{8, 7, 6, 5}, getRow(1, target));
        assertArrayEquals(new byte[]{12, 11, 10, 9}, getRow(2, target));
    }

    @Test
    void testInvertVertically() {
        inverter.invertVertically();
        assertArrayEquals(new byte[]{9, 10, 11, 12}, getRow(0, target));
        assertArrayEquals(new byte[]{5, 6, 7, 8}, getRow(1, target));
        assertArrayEquals(new byte[]{1, 2, 3, 4}, getRow(2, target));
    }

}