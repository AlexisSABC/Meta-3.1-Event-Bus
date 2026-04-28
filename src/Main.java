import Components.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("El Gólem Alquímico");

        EventBus bus = new EventBus();

        // Componentes
        SistemaDePedidos pedidos = new SistemaDePedidos(bus);
        new Barra(bus);
        new Cocina(bus);
        new SistemaDeSonido(bus);
        new PanelLED(bus);
        new SistemaDeHumo(bus);

        Banda banda = new Banda(bus);

        // Simulación
        pedidos.nuevoPedido("Mesa_5", "Pedido_123", List.of("Cerveza", "Hamburguesa"));

        banda.tocar();
    }
}