package ReservasCine;

public class Pelicula {
    String titulo;
    String genero;
    double duracion;
    int entradasDisponibles;
    int contador;
    Sala infosala;

    public Pelicula(String titulo, String genero, double duracion, Sala sala) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        //Cuando un cliente hace una reserva, las entradas deben disminuir
        this.entradasDisponibles = sala.capacidad;
        this.infosala = sala;
    }
    //Este metodo valida si hay asientos disponibles para vender la boleta e imprime el resultado
     void venderEntrada(int cantidadParaComprar){
        entradasDisponibles -= cantidadParaComprar;
        infosala.ocuparAsientos(cantidadParaComprar);
    }

    void mostrarPelicula(){
        System.out.println("\nPelicula: " + titulo + "\nDuracion: " + duracion+ " min\nGenero: "+ genero + "\nEntradas disponibles: " +entradasDisponibles);
    }
}
