package dependencia;

public class Carta {
    private String nombre;
    private int nivel;
    private int costo;
    private String calidad;

    public Carta(String nombre, int nivel, int costo, String calidad) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.costo = costo;
        this.calidad = calidad;
    }

    public String getNombre() { return nombre; }

    public int getNivel() { return nivel; }

    public int getCosto() { return costo; }

    public String getCalidad() { return calidad; }
}