package aliensarray.fo.aaf.editor.control;

public class PointTranslator{

    private final int maxSize;
    private final int maxTargetSize;

    public PointTranslator(int maxSize, int maxTargetSize){
        this.maxSize = maxSize;
        this.maxTargetSize = maxTargetSize;
    }

    public int trans(int x){

        double diff = (double)x/maxSize;
        return (int)(maxTargetSize*diff);

    }

}
