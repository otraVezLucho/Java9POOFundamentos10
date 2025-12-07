package SistemaCafeteria;

import java.util.ArrayList;

public class Cafeteria {
    String nombre;
    ArrayList<Pedido> listaPedidos;

    public Cafeteria(String nombre) {
        this.nombre = nombre;
        this.listaPedidos = new ArrayList<>();
    }

    void agregarPedidos(Pedido pedido){
        listaPedidos.add(pedido);
    }
    void mostrarPedidos(){
        for (Pedido pedido: listaPedidos){

            pedido.mostrarPedido();
        }
    }
    void ventasTotales(){
        double totalEntregados =0;
        double totalNoEntregados = 0;
        String separadorSecciones = "";
        String separadorContenedor = "";
        for (int i = 0; i<50;i++){
            separadorSecciones += "-";
            separadorContenedor += "*";
        }
        System.out.println("\n     "+separadorContenedor);
        System.out.println("\n     Resumen de Ventas Totales\n");
        System.out.println("     "+separadorSecciones);
        System.out.println("     Pedidos entregados\n");
        for (Pedido pedido: listaPedidos){

            if(pedido.estaEntregado){
                System.out.println("     * "+pedido.producto.nombre +" "+pedido.cantidadComprada + " Unidades "+ "Total: "+pedido.totalPedido());
                totalEntregados += pedido.totalPedido();
            }
        }
        System.out.println("\n     Total de pedidos entregados: "+totalEntregados);
        System.out.println("     "+separadorSecciones);

        System.out.println("\n     Pedidos sin entregar\n");
        for (Pedido pedido: listaPedidos){

            if(!pedido.estaEntregado) {
                System.out.println("     * "+pedido.producto.nombre +" "+pedido.cantidadComprada + " Unidades "+ "Total: "+pedido.totalPedido());
                totalNoEntregados += pedido.totalPedido();
            }
        }

        System.out.println("\n     Total de pedidos sin entregar: "+totalNoEntregados);
        System.out.println("     "+separadorSecciones);
        System.out.println("     "+separadorContenedor);
    }
}
