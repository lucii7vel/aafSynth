package aliensarray.fo.aaf.editor.data;

import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ColorPalette{

    private ColorPalette(){}

    private static final Map<Integer, Color> numbColorMap;
    private static final Map<Color, Integer> colorNumMap;
    static{

        numbColorMap = new HashMap<>();
        numbColorMap.put(0, Color.BLACK);
        numbColorMap.put(1, Color.web("#212529"));
        numbColorMap.put(2, Color.web("#343A40"));
        numbColorMap.put(3, Color.web("#495057"));
        numbColorMap.put(4, Color.web("#6C757D"));
        numbColorMap.put(5, Color.web("#ADB5BD"));
        numbColorMap.put(6, Color.web("#CED4DA"));
        numbColorMap.put(7, Color.web("#DEE2E6"));
        numbColorMap.put(8, Color.web("#E9ECEF"));
        numbColorMap.put(9, Color.web("#F8F9FA"));

        colorNumMap = numbColorMap.entrySet().stream().collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey));

    }

    public static Color getColor(int value){
        return numbColorMap.get(value);
    }

    public static int colorToNumb(Color color){
        return colorNumMap.getOrDefault(color, 0);
    }

    public static List<Color> getAvailableColors(){
        return numbColorMap.values().stream().toList();
    }

}
