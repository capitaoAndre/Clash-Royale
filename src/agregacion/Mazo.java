package agregacion;

import java.util.ArrayList;

public class Mazo {
    private String nombre;
    private double costoMazo;
    private ArrayList<Carta> cartas;

    public Mazo(String nombre, double costoMazo) {
        this.nombre = nombre;
        this.costoMazo = costoMazo;
        this.cartas = new ArrayList<>();
    }

    public void agregarCarta(Carta c) {
        if (cartas.size() < 8) {
            this.cartas.add(c);
        } else {
            System.out.println("El mazo " + nombre + " ya tiene 8 cartas");
        }
    }

    public void mostrarMazo() {
        System.out.println( " \n--- " + nombre + " --- ");
        for (Carta c : cartas) {
            System.out.println("\nNombre: " + c.getNombre() +
                    " \nNivel: " + c.getNivel()
                    + " \nCosto: " + c.getCosto() +
                    " \nCalidad: " + c.getCalidad());
        }
    }
}