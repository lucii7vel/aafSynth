package aliensarray.fo.aaf.editor;

import aliensarray.fo.aaf.editor.app.AppPreferences;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class SingletonTest {

    private static final List<Class<?>> testClasses = List.of(
            AppPreferences.class
    );

    @Test
    void constructorAccessTest(){

        for(Class<?> testClass : testClasses){
            for(Constructor<?> constructor : testClass.getConstructors()){
                assertFalse(constructor.canAccess(this));
            }
        }

    }

    @Test
    void instantiationTest(){

        final AtomicReference<Method> getInstanceContainer = new AtomicReference<>();

        for(Class<?> testClass : testClasses){
            assertDoesNotThrow(() -> getInstanceContainer.set(testClass.getMethod("getInstance")));

            try {
                Object testObjA = getInstanceContainer.get().invoke(null);
                Object testObjB = getInstanceContainer.get().invoke(null);

                assertEquals(testObjA, testObjB);
            }catch(IllegalAccessException e){
                fail("Can't access getInstance() method", e);
            }catch(InvocationTargetException e){
                fail("Can't test method due to in-method exception", e.getCause());
            }

        }

    }

}