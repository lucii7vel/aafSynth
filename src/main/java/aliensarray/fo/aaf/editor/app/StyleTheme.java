package aliensarray.fo.aaf.editor.app;

import java.util.List;

public enum StyleTheme{

    MOONLIGHT("Moonlight", "/style/moonlight.css"),
    PSYCHO("Psychopath Mode", "/style/psycho.css");

    private final String name;
    private final String styleCss;

    StyleTheme(String name, String styleCss){
        this.name = name;
        this.styleCss = styleCss;
    }

    public String getName(){
        return this.name;
    }

    public String getStyleCss(){
        return this.styleCss;
    }

    public static List<StyleTheme> getAvailableStyles(){
        return List.of(
                MOONLIGHT,
                PSYCHO
        );
    }

    @Override
    public String toString(){
        return getName();
    }

}
