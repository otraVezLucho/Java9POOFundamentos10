package SistemaCafeteria;

public class Pedido {
    static int contador =1;
    int id;
    Producto producto;
    int cantidadComprada;
    boolean estaEntregado;

    public Pedido(Producto producto, int cantidadComprada) {
        this.id = contador++;
        this.producto = producto;
        this.cantidadComprada = cantidadComprada;
        this.estaEntregado = false;
    }

    void entregarPedido(){
        estaEntregado = true;
        producto.ventaProducto(cantidadComprada);

    }
    double totalPedido(){
     return producto.precio * cantidadComprada;
    }

    void mostrarPedido(){
        if(!estaEntregado){
            System.out.println("\nDetalles Pedido No-"+id+" Sin Entregar\n"+producto.nombre + "\nCantidad: "+cantidadComprada+"\nPrecio Unidad: "+producto.precio+"\nTotal a Pagar: " +totalPedido());
        }else {
            System.out.println("\nDetalles Pedido No-"+id+" Entregado\n"+producto.nombre + "\nCantidad: "+cantidadComprada+"\nPrecio Unidad: "+producto.precio+"\nTotal a Pagar: " +totalPedido());
        }

    }
}
