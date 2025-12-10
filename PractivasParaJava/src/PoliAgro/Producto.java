package PoliAgro;

import java.time.LocalDate;

public abstract class Producto {
    private LocalDate fechaVencimiento;
    private int numLote;
    private String nombre;
    private int codigoIdentificacion;
    private Fabricante fabricante;
    private LocalDate fechaEnvasado;
    private PAIS paisOrigen;

    public Producto(LocalDate fechaVencimiento, int numLote, String nombre, int codigoIdentificacion, Fabricante fabricante, LocalDate fechaEnvasado, PAIS paisOrigen) {
        this.fechaVencimiento = fechaVencimiento;
        this.numLote = numLote;
        this.nombre = nombre;
        this.codigoIdentificacion = codigoIdentificacion;
        this.fabricante = fabricante;
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getNumLote() {
        return numLote;
    }

    public void setNumLote(int numLote) {
        this.numLote = numLote;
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

    public int getCodigoIdentificacion() {
        return codigoIdentificacion;
    }

    public void setCodigoIdentificacion(int codigoIdentificacion) {
        this.codigoIdentificacion = codigoIdentificacion;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }

    public void setFabricante(Fabricante fabricante) {
        this.fabricante = fabricante;
    }

    public LocalDate getFechaEnvasado() {
        return fechaEnvasado;
    }

    public void setFechaEnvasado(LocalDate fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    @Override
    public String toString() {
        return this.numLote + " " + this.codigoIdentificacion;
    }

    public abstract int TablaNutricional();


}
