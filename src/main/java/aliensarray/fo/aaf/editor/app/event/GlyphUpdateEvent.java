package aliensarray.fo.aaf.editor.app.event;

import aliensarray.fo.aaf.editor.reactions.Event;

import java.util.concurrent.atomic.AtomicReference;

public class GlyphUpdateEvent extends Event{

    private final AtomicReference<Short> updatedGlyphIndex;

    public GlyphUpdateEvent(short updateIndex){
        this.updatedGlyphIndex = new AtomicReference<>(updateIndex);
    }

    public short getUpdatedGlyphIndex(){
        return updatedGlyphIndex.get();
    }
}
