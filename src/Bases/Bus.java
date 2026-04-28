package Bases;

import java.util.function.Consumer;

public interface Bus{
    <T> void suscribir(Class<T> tipoEvento, Consumer<T> suscriptor);
    <T> void desuscribir(Class<T> tipoEvento, Consumer<T> suscriptor);
    void publicar(Object evento);
}