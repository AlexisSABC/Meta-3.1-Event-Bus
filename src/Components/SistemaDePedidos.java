package Components;

import Bases.Component;
import Events.PedidoRealizadoEvent;
import java.util.List;

public class SistemaDePedidos extends Component{
    // Inicializar objeto
    public SistemaDePedidos(EventBus bus){
        super(bus);
    }

    // Realizar nuevo pedido mediante datos especificos
    public void nuevoPedido(String mesaId, String pedidoId, List<String> items){
        System.out.println("-) Pedido recibido");
        getBus().publicar(new PedidoRealizadoEvent(mesaId, pedidoId, items));
    }
}