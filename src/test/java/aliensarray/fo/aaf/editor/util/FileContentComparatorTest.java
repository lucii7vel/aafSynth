package aliensarray.fo.aaf.editor.util;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileContentComparatorTest{

    @Test
    void equalsTest() throws IOException, NoSuchAlgorithmException{

        File a = new File(this.getClass().getResource("/content_comparator/a").getFile());
        File b = new File(this.getClass().getResource("/content_comparator/b").getFile());
        File c = new File(this.getClass().getResource("/content_comparator/c").getFile());

        try(InputStream aIs = new FileInputStream(a);
            InputStream bIs = new FileInputStream(b);
            InputStream cIs = new FileInputStream(c)){

            FileContentComparator aComparator = new FileContentComparator(a);
            FileContentComparator bComparator = new FileContentComparator(b);
            FileContentComparator cComparator = new FileContentComparator(c);

            byte[] aContent = aIs.readAllBytes();
            byte[] bContent = bIs.readAllBytes();
            byte[] cContent = cIs.readAllBytes();

            assertTrue(aComparator.isEqual(aContent));
            assertFalse(aComparator.isEqual(bContent));
            assertTrue(aComparator.isEqual(cContent));
            assertFalse(bComparator.isEqual(aContent));
            assertTrue(bComparator.isEqual(bContent));
            assertFalse(bComparator.isEqual(cContent));
            assertTrue(cComparator.isEqual(aContent));
            assertFalse(cComparator.isEqual(bContent));
            assertTrue(cComparator.isEqual(cContent));

        }

    }

}