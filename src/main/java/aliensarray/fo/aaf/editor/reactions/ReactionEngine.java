package aliensarray.fo.aaf.editor.reactions;

import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;

public class ReactionEngine implements EventListener{

    private static final Map<Class<? extends Event>, Queue<EventHandler<? extends Event>>> handlers;
    static{
        handlers = new HashMap<>();
    }

    private ReactionEngine(){}

    static <T extends Event>void handleEvent(T event){
        Optional.ofNullable(handlers.get(event.getClass()))
                .ifPresent(handlersQueue -> {
                    for(EventHandler<? extends Event> handler : handlersQueue){
                        handler.handle(event);
                    }
                });
    }

    public static <T extends Event>EventHandler<T> onEvent(Class<T> eventClass){
        EventHandler<T> handler = new EventHandler<>(eventClass);
        handlers.putIfAbsent(eventClass, new LinkedBlockingQueue<>());
        Queue<EventHandler<?>> classHandlersStack = handlers.get(eventClass);
        classHandlersStack.add(handler);
        return handler;
    }

}
