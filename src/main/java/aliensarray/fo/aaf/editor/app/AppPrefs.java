package aliensarray.fo.aaf.editor.app;

import java.util.prefs.Preferences;

public class AppPrefs{

    public static final StyleTheme DEFAULT_THEME = StyleTheme.MOONLIGHT;

    private AppPrefs(){}

    public static StyleTheme getTheme(){
        String styleThemeName = Preferences.userRoot().node("AAF_SYNTH").get("STYLE_THEME", "Moonlight");
        return StyleTheme.getAvailableStyles().stream()
                .filter(theme -> theme.getName().equals(styleThemeName))
                .findFirst()
                .orElse(DEFAULT_THEME);
    }

}
