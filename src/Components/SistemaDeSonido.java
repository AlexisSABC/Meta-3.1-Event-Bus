package Components;

import Bases.Component;
import Events.BandaTocandoEvent;

public class SistemaDeSonido extends Component{
    // Inicializar objeto
    public SistemaDeSonido(EventBus bus){
        super(bus);
        getBus().suscribir(BandaTocandoEvent.class, this::ajustar);
    }

    // Realizar accion mediante evento especial
    private void ajustar(BandaTocandoEvent event){
        System.out.println("-) Ajustando ecualizador para: " + event.nombreCancion());
    }
}