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

    @Test
    void lastLocationTest(){

        try{
            Preferences preferences = Preferences.userNodeForPackage(AppPreferences.class);
            preferences.clear();
            AppPreferences.getInstance().reload();

            assertEquals(System.getProperty("user.home"), AppPreferences.getInstance().getLastLocation());

            preferences.put(PreferencesProperties.PREF_LAST_LOCATION, "/user/test_location");
            AppPreferences.getInstance().reload();

            assertEquals("/user/test_location", AppPreferences.getInstance().getLastLocation());

            AppPreferences.getInstance().setLastLocation("/user/test_location_2");
            assertEquals("/user/test_location_2", AppPreferences.getInstance().getLastLocation());

        }catch(BackingStoreException e){
            fail("Problems with backing store", e);
        }

    }

}