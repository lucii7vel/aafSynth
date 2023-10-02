package aliensarray.fo.aaf.editor.app;

import aliensarray.fo.aaf.AafScanner;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.*;

class FileAccessorTest{

    private static final int MAX_SIZE = 24;
    private static final String TEST_FILE_PATH = "/file_accessor/TEST.AAF";

    @Test
    void saveTest() throws NoSuchAlgorithmException, IOException{

        File testFile = new File(this.getClass().getResource(TEST_FILE_PATH).getFile());

        FileAccessor testAccessor = new FileAccessor(testFile);

        testAccessor.modify(aafFile ->  {
            int defHeight = aafFile.getGlyphs().get(0).getHeight();
            aafFile.getGlyphs().get(0).setHeight(defHeight + (defHeight > MAX_SIZE ? - 1 : 1));
        });

        testAccessor.save();

        assertEquals(AafScanner.read(testFile).getGlyphs().get(0), testAccessor.getGlyph(0));

        modifiedStateChangeOnSaveTest(testAccessor);

    }

    void modifiedStateChangeOnSaveTest(FileAccessor testAccessor) throws IOException{

        assertFalse(testAccessor.isModified());

        testAccessor.modify(aafFile -> {
            int defHeight = aafFile.getGlyphs().get(0).getHeight();
            aafFile.getGlyphs().get(0).setHeight(defHeight + (defHeight > MAX_SIZE ? - 1 : 1));
        });

        assertTrue(testAccessor.isModified());
        testAccessor.save();
        assertFalse(testAccessor.isModified());

    }

}