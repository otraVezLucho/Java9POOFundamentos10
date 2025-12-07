package ReservasCine;

public class Sala {
    private static int contador = 1;     // ← compartido por TODAS las salas
    private int identificador;
    String tipoSala;
    int capacidad;
    int asientosOcupados;

    public Sala (String tipoSala, int capacidad) {
        this.identificador = contador++;
        this.tipoSala = tipoSala;
        this.capacidad = capacidad;
        this.asientosOcupados = 0;
    }
    //Este metodo válida si hay asientos disponibles para ocuparlos, también se va a utilizar en la clase Pelicula para vender las entradas
    void ocuparAsientos(int boletas){
        if (capacidad >= boletas && boletas > 0){
            asientosOcupados += boletas;
            capacidad -=boletas;


            System.out.println("\nSala "+identificador+"\n"+boletas+" boletos vendidos.\nSe han ocupado " + boletas+ " asientos.\nQuedan disponible "+capacidad+" asientos.\n");
        }else{
            System.out.println("\nNo hay asientos disponibles");
        }



    }
    void mostrarInfoSala(){
        System.out.println("\nInformacion de Sala "+ identificador +"\nTipo de Sala -> "+tipoSala+"\nAsientos ocupados -> "+asientosOcupados+"\nCapacidad -> "+capacidad);
    }

}
