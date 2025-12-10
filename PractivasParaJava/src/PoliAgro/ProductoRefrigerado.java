package PoliAgro;

import java.time.LocalDate;

public class ProductoRefrigerado extends Producto{
    private int temperaturaRecomendada;

    public ProductoRefrigerado(LocalDate fechaVencimiento, int numLote, String nombre, int codigoIdentificacion, Fabricante fabricante, LocalDate fechaEnvasado, PAIS paisOrigen, int temperaturaRecomendada) {
        super(fechaVencimiento, numLote, nombre, codigoIdentificacion, fabricante, fechaEnvasado, paisOrigen);
        this.temperaturaRecomendada = temperaturaRecomendada;
    }

    public int getTemperaturaRecomendada() {
        return temperaturaRecomendada;
    }

    public void setTemperaturaRecomendada(int temperaturaRecomendada) {
        this.temperaturaRecomendada = temperaturaRecomendada;
    }

    @Override
    public int TablaNutricional() {
        return 0;
    }
}
