package Bases;

import Components.EventBus;

public class Component{
    // Bus de Eventos
    private final EventBus bus;

    // Inicializar
    public Component(EventBus bus){
        this.bus = bus;
    }

    // Recuperar Bus
    public EventBus getBus(){
        return bus;
    }
}
