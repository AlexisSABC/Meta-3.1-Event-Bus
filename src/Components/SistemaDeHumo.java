package Components;

import Bases.Component;
import Events.BandaTocandoEvent;

public class SistemaDeHumo extends Component{
    // Inicializar objeto
    public SistemaDeHumo(EventBus bus){
        super(bus);
        getBus().suscribir(BandaTocandoEvent.class, this::reaccionar);
    }

    // Reaccion a evento especial
    private void reaccionar(BandaTocandoEvent event){
        if(event.nombreCancion().equalsIgnoreCase("Through the Fire and Flames")){
            System.out.println("-) Maquina de humo activada");
        }
    }
}