package PoliAgro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;

public class Empresa {
    private int id;
    private String nombre;
    private ArrayList<Producto> productos;

    public Empresa(int id, String nombre, HashSet<ProductoFresco> productosFrescos, HashSet<ProductoRefrigerado> productosRefrigerados) {
        this.id = id;
        this.nombre = nombre;
        this.productos = productos;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public void AgregarProducto(Producto p){
        productos.add(p);
    }

    public Producto ProductoConFechaMAsLejana(Producto producto1, Producto producto2){
        LocalDate fechaProducto1 = producto1.getFechaVencimiento();
        LocalDate fechaProducto2 = producto2.getFechaVencimiento();

        if (fechaProducto1.isBefore(fechaProducto2)){
            return producto1;
        }
        else if (fechaProducto2.isBefore(fechaProducto1)) {
            return producto2;
        }
        else{
            return null;
        }
    }

    public Producto UltimoEnvasadoDeLaLista(ArrayList<Producto> listaProductos){
        Producto ultimoEnvasado = listaProductos.get(0);
        for (int i= 0; i < listaProductos.size() - 1; i++){
            if (listaProductos.get(i).getFechaEnvasado().isBefore(listaProductos.get(i + 1).getFechaEnvasado())){
                ultimoEnvasado = listaProductos.get(i + 1);
            }
        }
        return ultimoEnvasado;
    }

    public int ProductoFrescoEnvasadoRecientemente(){
        ArrayList<ProductoFresco> ProductosFrescos;
    }

    public void CantidadProdusctosPorPais() {
        for (PAIS p : PAIS.values()){
            int contador = 0;
            for (int i = 0; i < productos.size(); i++) {
                if (productos.get(i).getPaisOrigen() == p){
                    contador ++;
                }
            }
            System.out.println("el pais " + p + "tiene" + contador + "productos");
        }
    }
}
