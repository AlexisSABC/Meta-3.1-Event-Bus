package Components;

import Bases.Component;
import Events.BandaTocandoEvent;

public class Banda extends Component{
    // Inicializar objeto
    public Banda(EventBus bus){
        super(bus);
    }

    // Realizar accion mediante hilo
    public void tocar(){
        new Thread(() -> {
            try{
                Thread.sleep(3000);
            }catch(InterruptedException ignored){}

            BandaTocandoEvent event = new BandaTocandoEvent(
                    "Los Seguidores de Dijkstra",
                    "Through the Fire and Flames",
                    180
            );

            System.out.println("-) Banda tocando");
            getBus().publicar(event);
        }).start();
    }
}