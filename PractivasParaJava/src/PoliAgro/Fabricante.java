package PoliAgro;

public class Fabricante {
    private String nombre;
    private PAIS paisOrigen;

    public Fabricante(String nombre, PAIS paisOrigen) {
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public PAIS getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(PAIS paisOrigen) {
        this.paisOrigen = paisOrigen;
    }
}
