package aliensarray.fo.aaf.editor.app.actions;

import aliensarray.fo.aaf.editor.app.FileAccessor;
import aliensarray.fo.aaf.editor.util.GlyphInverter;

public class GlyphInvertAction implements Action{

    public enum InvertDirection{
        HORIZONTAL,
        VERTICAL
    }

    private final InvertDirection direction;
    private final FileAccessor accessor;
    private final int index;

    public GlyphInvertAction(FileAccessor accessor, int index, InvertDirection direction){
        this.direction = direction;
        this.accessor = accessor;
        this.index = index;
    }

    @Override
    public void run(){
        accessor.modify(aaf -> {
            GlyphInverter inverter = new GlyphInverter(aaf.getGlyphs().get(index));
            if(direction.equals(InvertDirection.HORIZONTAL)) inverter.invertHorizontally();
            else inverter.invertVertically();
        });
    }

    @Override
    public void undo(){
        this.run();
    }

}
