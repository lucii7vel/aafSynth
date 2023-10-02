package aliensarray.fo.aaf.editor.util;

import org.junit.jupiter.api.Test;

import java.io.*;
import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.*;

class FileContentComparatorTest{

    @Test //a equals c and not equals b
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

    @Test
    void updateTest() throws IOException, NoSuchAlgorithmException{

        File a = new File(this.getClass().getResource("/content_comparator/a").getFile());
        File temp = new File(a.getParent() + File.separator + "temp");
        if(temp.exists() || temp.createNewFile()){

            try(FileInputStream originalIO = new FileInputStream(a);
                FileOutputStream tempIO = new FileOutputStream(temp)){

                byte[] originalContent = originalIO.readAllBytes();
                tempIO.write(originalContent);

                FileContentComparator tempComparator = new FileContentComparator(temp);
                assertTrue(tempComparator.isEqual(originalContent));

                tempIO.write(originalContent, 0, originalContent.length/2);

                tempComparator.update();
                assertFalse(tempComparator.isEqual(originalContent));

            }

        }else fail();

    }

}