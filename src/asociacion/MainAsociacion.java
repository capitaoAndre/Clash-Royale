package asociacion;

public class MainAsociacion {
        public static void main(String[] args) {
            Clan clan = new Clan("Kira", 40, 63222);

            Jugador j1 = new Jugador("Sio", 6000, 40);
            Jugador j2 = new Jugador("Salem", 4500, 37);

            clan.agregarJugador(j1);
            clan.agregarJugador(j2);

            clan.mostrarJugador();

        }
    }
