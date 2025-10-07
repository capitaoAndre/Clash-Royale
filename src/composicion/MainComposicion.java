package composicion;

public class MainComposicion {
    public static void main(String[] args) {
        Arena arena1 = new Arena("Santuario del silencio",18,  12);
        Arena arena2 = new Arena( "Escondite de los pillos", 13, 10);

        arena1.mostrarArena();
        arena2.mostrarArena();

        arena1 = null;
        System.out.println("\nArena 1 eliminada, sus torres ya no existen");

    }
}