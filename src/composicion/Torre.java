package composicion;

public class Torre {
    private String tipo;
    private int nivel;
    private int vida;

    public Torre( String tipo, int nivel, int vida) {
        this.tipo = tipo;
        this.nivel = nivel;
        this.vida = vida;
    }

    public void mostrarTorre() {
        System.out.println("\nTorre: " + tipo +
                "\nNivel: " + nivel +
                "\nVida: " + vida);
    }
}