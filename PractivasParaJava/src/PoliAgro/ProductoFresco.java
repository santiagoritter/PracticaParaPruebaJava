package PoliAgro;

import java.time.LocalDate;

public class ProductoFresco extends Producto{


    public ProductoFresco(LocalDate fechaVencimiento, int numLote, String nombre, int codigoIdentificacion, Fabricante fabricante, LocalDate fechaEnvasado, PAIS paisOrigen) {
        super(fechaVencimiento, numLote, nombre, codigoIdentificacion, fabricante, fechaEnvasado, paisOrigen);
    }

    @Override
    public int TablaNutricional() {
        return 0;
    }
}
