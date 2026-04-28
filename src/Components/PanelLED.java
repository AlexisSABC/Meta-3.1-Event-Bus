package Components;

import Bases.Component;
import Events.*;

public class PanelLED extends Component{
    // Inicializar objeto
    public PanelLED(EventBus bus) {
        super(bus);
        getBus().suscribir(BebidaServidaEvent.class, this::mostrarBebida);
        getBus().suscribir(ComidaPreparadaEvent.class, this::mostrarComida);
        getBus().suscribir(BandaTocandoEvent.class, this::mostrarMusica);
    }

    // Reacciones a diversos eventos especiales
    private void mostrarBebida(BebidaServidaEvent e){
        System.out.println("-) [Panel Led] Nueva bebida en mesa " + e.mesaId());
    }

    private void mostrarComida(ComidaPreparadaEvent e){
        System.out.println("-) [Panel Led] Comida lista para pedido " + e.pedidoId());
    }

    private void mostrarMusica(BandaTocandoEvent e){
        System.out.println("-) [Panel Led] Tocando: " + e.nombreCancion());
    }
}