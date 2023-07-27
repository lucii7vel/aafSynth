package aliensarray.fo.aaf.editor.app;

import org.slf4j.LoggerFactory;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Helper class for retrieving properties from local resources
 */
public class Localization{

    private static final String LOCAL_RESOURCES_BASE_BUNDLE_NAME = "strings";

    private Localization(){}

    public static String get(String property){
        return get(property, property);
    }

    public static String get(String property, String defaultValue){

        try{

            return ResourceBundle.getBundle(
                    LOCAL_RESOURCES_BASE_BUNDLE_NAME,
                    AppPreferences.getInstance().getLocale()
            ).getString(property);
        }catch(MissingResourceException e){
            LoggerFactory.getLogger(Localization.class).warn("Can't find locale property {}", property);
            return defaultValue;
        }

    }

}
