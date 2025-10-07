package dependencia;

public class Jugador {
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void usarCarta (Carta carta) {
        System.out.println("Jugador " + nombre + " ha usado la carta " + carta.getNombre());
    }
}