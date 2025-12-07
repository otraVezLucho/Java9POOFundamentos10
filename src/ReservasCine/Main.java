package ReservasCine;

public class Main {
    public static void main(String[] args) {
        Sala sala1 = new Sala("Imax3d",100); //Esta sala es para Anabelle
        Pelicula pelicula1 = new Pelicula("Anabelle", "Terror",120, sala1);
        Sala sala2 = new Sala("2d",100);
        Pelicula pelicula2 = new Pelicula("Minions", "Animada",95, sala2);
        Reserva reserva1 = new Reserva(sala1,pelicula1,"Marco");
        reserva1.procesarReservar(3);
        Reserva reserva2 = new Reserva(sala2,pelicula2,"Maria");
        reserva2.procesarReservar(6);
        Reserva reserva3 = new Reserva(sala1,pelicula1,"Juan");
        reserva3.procesarReservar(2);
        Reserva reserva4 = new Reserva(sala2,pelicula2,"Juan");
        reserva4.procesarReservar(4);
    }
}
