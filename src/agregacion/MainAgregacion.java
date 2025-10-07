package agregacion;

public class MainAgregacion {
    public static void main(String[] args) {
        Mazo mazo1 = new Mazo("Mazo 1", 3.9);
        Mazo mazo2 = new Mazo("Mazo 2", 4.3);

        Carta c1 = new Carta("Caballero Dorado", 14, 4, "Campeón");
        Carta c2 = new Carta("Arquero Mágico", 13, 4, "Legendaria");
        Carta c3 = new Carta("Dragón Eléctrico", 14, 5, "Épica");
        Carta c4 = new Carta("Bebé Dragón", 13, 4, "Épica");
        Carta c5 = new Carta("Tornado", 12, 3, "Épica");
        Carta c6 = new Carta("Ejército de Esqueletos", 14, 3, "Común");
        Carta c7 = new Carta("Barril de Duendes", 13, 3, "Épica");
        Carta c8 = new Carta("Veneno", 14, 4, "Épica");
        Carta c9 = new Carta("Bandida", 13, 3, "Legendaria");

        mazo1.agregarCarta(c1);
        mazo1.agregarCarta(c2);
        mazo1.agregarCarta(c3);
        mazo1.agregarCarta(c4);
        mazo1.agregarCarta(c5);
        mazo1.agregarCarta(c6);
        mazo1.agregarCarta(c7);
        mazo1.agregarCarta(c8);

        mazo2.agregarCarta(c1);
        mazo2.agregarCarta(c2);
        mazo2.agregarCarta(c3);
        mazo2.agregarCarta(c4);
        mazo2.agregarCarta(c5);
        mazo2.agregarCarta(c6);
        mazo2.agregarCarta(c7);
        mazo2.agregarCarta(c9);

        mazo1.mostrarMazo();
        mazo2.mostrarMazo();

        System.out.println("\nUna carta puede existir sin estar en un mazo:");
        System.out.println("\nNombre: " + c5.getNombre() +
                "\nNivel: " + c5.getNivel() +
                "\nCosto: " + c5.getCosto() +
                "\nCalidad: " + c5.getCalidad());
    }
}
