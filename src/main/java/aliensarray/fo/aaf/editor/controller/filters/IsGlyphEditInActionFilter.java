package aliensarray.fo.aaf.editor.controller.filters;

import aliensarray.fo.aaf.editor.app.ApplicationContext;
import aliensarray.fo.aaf.editor.app.GlyphEditContext;

import java.util.Optional;
import java.util.function.BooleanSupplier;

public class IsGlyphEditInActionFilter implements BooleanSupplier{

    @Override
    public boolean getAsBoolean(){
        Optional<GlyphEditContext> editContext = Optional.ofNullable(ApplicationContext.getGlyphEditContext());
        return editContext.isPresent() && editContext.get().getGlyphIndex() != -1;
    }

}
