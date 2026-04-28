package Components;

import Bases.Component;
import Events.ComidaPreparadaEvent;
import Events.PedidoRealizadoEvent;

public class Cocina extends Component{
    // Inicializar objeto
    public Cocina(EventBus bus){
        super(bus);
        bus.suscribir(PedidoRealizadoEvent.class, this::procesarPedido);
    }

    // Procesar pedido utilizando evento
    private void procesarPedido(PedidoRealizadoEvent event){
        event.items().stream()
                .filter(item -> item.equalsIgnoreCase(event.items().get(1)))
                .forEach(plato -> {
                    try{
                        Thread.sleep(5000);
                    }catch(InterruptedException ignored){}

                    System.out.println("-) Comida preparada");
                    getBus().publicar(new ComidaPreparadaEvent(event.pedidoId(), plato));
                });
    }
}