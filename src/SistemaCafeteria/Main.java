package SistemaCafeteria;

public class Main {
    public static void main(String[] args) {
        Producto jugo = new Producto("Jugo de Mango",3500);
        Producto jugo2 = new Producto("Jugo de Durazno",3500);
        Producto jugo3 = new Producto("Jugo de Manzana",3500);
        Producto cafe = new Producto("cafe",2000);
        Producto capucchino = new Producto("capucchino",5000);
        Producto latte = new Producto("latte",3800);
        Producto chocolate = new Producto("chocolate",3800);

        Pedido pedido1 = new Pedido(jugo,2); //Entregado
        Pedido pedido2 = new Pedido(latte,6);
        Pedido pedido3 = new Pedido(chocolate,1);
        Pedido pedido4 = new Pedido(capucchino,3); //Entregado
        Pedido pedido5 = new Pedido(jugo3,4); //Entregado


        //Aca se entrega el pedido no 1
        pedido1.entregarPedido();
        pedido2.entregarPedido();
        //pedido3.entregarPedido();
        pedido4.entregarPedido();

        Cafeteria donaSofia = new Cafeteria("Cafeteria Doña Sofia");
        donaSofia.agregarPedidos(pedido1);
        donaSofia.agregarPedidos(pedido2);
        donaSofia.agregarPedidos(pedido3);
        donaSofia.agregarPedidos(pedido4);
        donaSofia.agregarPedidos(pedido5);
        donaSofia.mostrarPedidos();
        donaSofia.ventasTotales();



    }
}
