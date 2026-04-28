package Components;

import Bases.Component;
import Events.BebidaServidaEvent;
import Events.PedidoRealizadoEvent;

public class Barra extends Component {
    // Inicializar objeto
    public Barra(EventBus bus){
        super(bus);
        getBus().suscribir(PedidoRealizadoEvent.class, this::procesarPedido);
    }

    // Procesar pedido utilizando evento especial
    private void procesarPedido(PedidoRealizadoEvent event){
        event.items().stream()
                .filter(item -> item.equalsIgnoreCase(event.items().get(0)))
                .forEach(bebida -> {
                    try{
                        Thread.sleep(2000);
                    }catch(InterruptedException ignored) {}

                    System.out.println("-) Bebida servida");
                    getBus().publicar(new BebidaServidaEvent(event.mesaId(), bebida));
                });
    }
}