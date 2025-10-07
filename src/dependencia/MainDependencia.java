package dependencia;

public class MainDependencia {
    public static void main(String[] args) {
        Jugador j1 = new Jugador("Salem");

        Carta c1 = new Carta("Torre Infernal", 12, 5, "Especial");
        Carta c2 = new Carta("Tronco", 14, 2, "Legendaria");

        j1.usarCarta(c1);
        j1.usarCarta(c2);

    }
}