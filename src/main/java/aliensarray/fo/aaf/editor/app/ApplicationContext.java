package aliensarray.fo.aaf.editor.app;

public class ApplicationContext{

    private static GlyphEditContext workingGlyphContext;

    private ApplicationContext(){}


    public static GlyphEditContext getGlyphEditContext(){
        return workingGlyphContext;
    }

    public static void setWorkingGlyphContext(GlyphEditContext glyphEditContext){
        ApplicationContext.workingGlyphContext = glyphEditContext;
    }

}
