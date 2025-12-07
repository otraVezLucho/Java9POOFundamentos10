package ReservasCine;

public class Reserva {
    Sala sala;
    Pelicula pelicula;
    String nombreCliente;

    public Reserva(Sala sala, Pelicula pelicula, String nombreCliente) {
        this.sala = sala;
        this.pelicula = pelicula;
        this.nombreCliente = nombreCliente;
    }

    void procesarReservar(int cantidadBoletas){
        String separador="";
        for (int i = 0; i < 30;i++) {
            separador += "-";
        }
        System.out.println(separador);
        System.out.println("Reserva a nombre de "+nombreCliente);
        pelicula.mostrarPelicula();
        pelicula.venderEntrada(cantidadBoletas);
        System.out.println(separador);
    }
}
