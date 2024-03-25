package aliensarray.fo.aaf.editor.reactions;

import java.util.function.Consumer;

public class EventHandler<T extends Event>{

    private final Class<T> eventClass;
    private Consumer<T> onEvent;

    public EventHandler(Class<T> eventClass){
        this.eventClass = eventClass;
    }

    public void exec(Consumer<T> onEvent){
        this.onEvent = onEvent;
    }

    public <E extends Event>void handle(E event){
        if(eventClass.isInstance(event)){
            if(onEvent == null) throw new IllegalStateException("There is nothing to do. Use exec() to set event consumer");
            this.onEvent.accept(eventClass.cast(event));
        }else throw new IllegalArgumentException(
                String.format("Expected event of type %s but get %s instead%n", eventClass, event.getClass())
        );
    }

    public Class<T> getEventClass(){
        return this.eventClass;
    }

}
