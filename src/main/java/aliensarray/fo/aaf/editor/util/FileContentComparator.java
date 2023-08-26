package aliensarray.fo.aaf.editor.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class FileContentComparator{

    private final MessageDigest md;
    private final String originalHash;

    public FileContentComparator(File originalFile) throws NoSuchAlgorithmException, IOException{
        try(InputStream fileIs = new FileInputStream(originalFile)){
            this.md = MessageDigest.getInstance("MD5");
            originalHash = new String(md.digest(fileIs.readAllBytes()));
        }
    }

    public boolean isEqual(byte[] target){
        return new String(md.digest(target)).equals(originalHash);
    }

}
