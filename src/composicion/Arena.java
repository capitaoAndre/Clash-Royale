package composicion;

import java.util.ArrayList;

public class Arena {
    private String nombre;
    private int numeroArena;
    private ArrayList<Torre> torres;

    public Arena(String nombre, int numeroArena, int nivelTorres) {
        this.nombre = nombre;
        this.numeroArena = numeroArena;
        this.torres = new ArrayList<>();

        torres.add(new Torre("Rey", nivelTorres, 4000));
        torres.add(new Torre("Princesa 1", nivelTorres, 2000));
        torres.add(new Torre("Princesa 2", nivelTorres, 2000));
    }

    public void mostrarArena() {
        System.out.println(" \n--- Arena " + numeroArena + ": " + nombre + " ---");
        for (Torre torre : torres) {
            torre.mostrarTorre();
        }

    }
}