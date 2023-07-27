package aliensarray.fo.aaf.editor.app;

import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

import static org.junit.jupiter.api.Assertions.*;

class AppPreferencesTest{

    @Test
    void testLocale(){

        try{
            Preferences prefs = Preferences.userNodeForPackage(AppPreferences.class);
            prefs.clear();
            AppPreferences.getInstance().reload();

            Locale defaultLocale = AppPreferences.getInstance().getLocale();
            assertEquals(Locale.of("en", "US"), defaultLocale);

            prefs.put(PreferencesProperties.PREF_LOCALE_LANG, "es");
            prefs.put(PreferencesProperties.PREF_LOCALE_COUNTRY, "MX");
            AppPreferences.getInstance().reload();
            Locale customLocale = AppPreferences.getInstance().getLocale();
            assertEquals(Locale.of("es", "MX"), customLocale);

        }catch(BackingStoreException e){
            fail("Can't clear preferences storage", e);
        }

    }

}