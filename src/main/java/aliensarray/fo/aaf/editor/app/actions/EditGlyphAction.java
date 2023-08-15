package aliensarray.fo.aaf.editor.app.actions;

public class EditGlyphAction implements Action{

    private final short glyphIndex;
    private final Action glyphEditAction;

    public EditGlyphAction(short glyphIndex, Action glyphEditAction){
        this.glyphIndex = glyphIndex;
        this.glyphEditAction = glyphEditAction;
    }

    @Override
    public void run(){
        this.glyphEditAction.run();
    }

    @Override
    public void undo(){
        this.glyphEditAction.undo();
    }

    public short getGlyphIndex(){
        return glyphIndex;
    }

}
