package aliensarray.fo.aaf.editor.app;

import org.slf4j.LoggerFactory;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

public class AppPreferences{

    private static final AppPreferences instance;
    static{
        instance = new AppPreferences();
    }

    private final Preferences preferences;
    private Locale locale;

    private AppPreferences(){
        this.preferences = Preferences.userNodeForPackage(this.getClass());
        reload();
    }

    public void reload(){

        try{
            this.preferences.sync();
        }catch(BackingStoreException e){
            LoggerFactory.getLogger(this.getClass()).error("Can't read user preferences", e);
        }

        final String localeLang = preferences.get(
                PreferencesProperties.PREF_LOCALE_LANG,
                PreferencesProperties.PREF_LOCALE_LANG_DEFAULT
        );
        final String localeCountry = preferences.get(
                PreferencesProperties.PREF_LOCALE_COUNTRY,
                PreferencesProperties.PREF_LOCALE_COUNTRY_DEFAULT
        );

        this.locale = Locale.of(localeLang, localeCountry);

    }

    public static AppPreferences getInstance(){
        return instance;
    }

    public Locale getLocale() {
        return locale;
    }

    public String getLastLocation(){
        return preferences.get(PreferencesProperties.PREF_LAST_LOCATION, System.getProperty("user.home"));
    }

    public void setLastLocation(String path){
        preferences.put(PreferencesProperties.PREF_LAST_LOCATION, path);
    }

    public Charset getLastCodePage(){
        String charsetName = preferences.get(PreferencesProperties.PREF_LAST_CODE_PAGE, Charset.defaultCharset().name());
        return Charset.forName(charsetName);
    }

    public void setLastCodePage(Charset codePage){
        preferences.put(PreferencesProperties.PREF_LAST_CODE_PAGE, codePage.name());
    }

}
