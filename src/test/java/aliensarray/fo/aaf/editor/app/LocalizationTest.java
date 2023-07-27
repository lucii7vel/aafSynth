package aliensarray.fo.aaf.editor.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LocalizationTest{

    @Test
    void getPropertyTest(){
        assertDoesNotThrow(() -> Localization.get("0", "default"));
        assertEquals("default", Localization.get("0", "default"));
        assertEquals(Localization.get("0"), Localization.get("0", "0"));
    }

}