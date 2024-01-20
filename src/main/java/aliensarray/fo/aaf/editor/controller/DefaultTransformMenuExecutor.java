package aliensarray.fo.aaf.editor.controller;

import aliensarray.fo.aaf.editor.app.ApplicationContext;
import aliensarray.fo.aaf.editor.app.GlyphEditContext;
import aliensarray.fo.aaf.editor.app.actions.EditGlyphAction;
import aliensarray.fo.aaf.editor.app.actions.GlyphInvertAction;
import aliensarray.fo.aaf.editor.app.event.GlyphUpdateEvent;
import aliensarray.fo.aaf.editor.controller.model.TransformMenuExecutor;
import javafx.event.ActionEvent;

import java.util.Optional;

public class DefaultTransformMenuExecutor implements TransformMenuExecutor{

    @Override
    public void invertHorizontally(ActionEvent event){
        invert(GlyphInvertAction.InvertDirection.HORIZONTAL);
    }

    @Override
    public void invertVertically(ActionEvent event){
        invert(GlyphInvertAction.InvertDirection.VERTICAL);
    }

    private void invert(GlyphInvertAction.InvertDirection direction){
        Optional<GlyphEditContext> glyphEditContext = Optional.ofNullable(ApplicationContext.getGlyphEditContext());
        if(glyphEditContext.isEmpty()) return;
        final short index = (short)glyphEditContext.get().getGlyphIndex();
        glyphEditContext.get().executeAction(
                new EditGlyphAction(index, new GlyphInvertAction(glyphEditContext.get().getFileAccessor(), index, direction)),
                () -> new GlyphUpdateEvent(index)
        );
    }

}
