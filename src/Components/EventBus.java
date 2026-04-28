package Components;

import Bases.Bus;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class EventBus implements Bus{
    // Mapa de subscriptores del sistema
    private final Map<Class<?>, List<Consumer<Object>>> subscribers = new ConcurrentHashMap<>();

    // Agregar elemento por subscripcion
    public <T> void suscribir(Class<T> tipoEvento, Consumer<T> suscriptor){
        subscribers.computeIfAbsent(tipoEvento, k -> new ArrayList<>()).add((Consumer<Object>) suscriptor);
    }

    // Eliminar elemento desubscribiendo
    public <T> void desuscribir(Class<T> tipoEvento, Consumer<T> suscriptor){
        List<Consumer<Object>> subs = subscribers.get(tipoEvento);
        if(subs != null){
            subs.remove(suscriptor);
        }
    }

    // Publicar un evento
    public void publicar(Object evento){
        Class<?> tipo = evento.getClass();
        List<Consumer<Object>> subs = subscribers.get(tipo);

        if(subs != null){
            for(Consumer<Object> sub : subs){
                sub.accept(evento);
            }
        }
    }
}