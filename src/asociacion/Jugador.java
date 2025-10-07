package asociacion;

public class Jugador {
    private String nombre;
    private int copas;
    private int nivel;

    public Jugador(String nombre, int copas, int nivel) {
        this.nombre = nombre;
        this.copas = copas;
        this.nivel = nivel;
    }

    public String getNombre() {return nombre;}

    public int getCopas() {return copas;}

    public int getNivel() {return nivel;}
}