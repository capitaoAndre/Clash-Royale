package asociacion;

import java.util.ArrayList;

public class Clan {
    private String nombre;
    private int cantidadMiembros;
    private int puntosClan;
    private ArrayList<Jugador> jugadores;

    public Clan(String nombre, int cantidadMiembros, int puntosClan) {
        this.nombre = nombre;
        this.cantidadMiembros = cantidadMiembros;
        this.puntosClan = puntosClan;
        this.jugadores = new ArrayList<>();
    }

    public void agregarJugador(Jugador j) {
        this.jugadores.add(j);
    }

    public void mostrarJugador() {
        System.out.println("Clan: " + nombre);
        for (Jugador j : jugadores) {
            System.out.println("\nJugador:" + j.getNombre() +
                    " \nCopas:" + j.getCopas() +
                    " \nNivel:" + j.getNivel());
        }
    }
}
