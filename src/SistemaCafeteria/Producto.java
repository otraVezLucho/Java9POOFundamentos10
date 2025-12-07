package SistemaCafeteria;

public class Producto {
    String nombre;
    double precio;
    int cantidadVendidos;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadVendidos =0;
    }

    //Marca la venta del producto y muestra un mensaje con lo vendido
    int ventaProducto(int cantidad){
        return cantidadVendidos += cantidad;
    }


    void mostrarProducto(){
        System.out.println("\n"+nombre+ " $"+precio+"\nSe han vendido "+cantidadVendidos+" unidades");
    }
}
