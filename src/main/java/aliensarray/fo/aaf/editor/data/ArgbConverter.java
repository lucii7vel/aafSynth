package aliensarray.fo.aaf.editor.data;

import javafx.scene.paint.Color;

public class ArgbConverter{

    private ArgbConverter(){}

    public static int argb(Color color){
        return (format(color.getOpacity()) << 24) +
                (format(color.getRed()) << 16) +
                (format(color.getGreen()) << 8) +
                format(color.getBlue());
    }

    private static int format(double value){
        return Math.round((float)(255*value));
    }

}
