package cl.unab.carrent.model;

import java.util.ArrayList;

public class ArriendoCuota {

    private int cantCuotas;
    
    public ArriendoCuota(int numArriendo, String fechaArriendo, int dias, int cantCuotas) {

        this.cantCuotas = cantCuotas;
    }

    public boolean ingresarArriendoConCuota(int precioDia) {
        // Este método evalúa los datos del arriendo instanciado (invocando la función evaluarArriendo) 
        // retornando true si la operación fue exitosa y false si no lo fue. 
        // En el caso de que la operación sea exitosa, este método automáticamente dejará el vehículo arrendado con condición A 
        // y para aplicar correctamente la relación compuesta entre los objetos arriendo y cuotas, 
        // asignará las cuotas respectivas del arriendo invocando la función definida en c).
    }

    public ArrayList<CuotaArriendo> generarCuotas(int precioDia) {
        // operación que se ejecuta al guardar un arriendo exitoso al sistema, que recibe el precio por día del arriendo 
        // y crea las cuotas según la siguiente especificación:
            // - El número de cada cuota es un correlativo que comienza en 1 y se aumenta en uno para las cuotas siguientes.
            // - El valor de cada cuota es la división entre monto a pagar y cantidad de cuotas.
            // - Todas las cuotas deben quedar inicialmente con pagada igual a False.
            // - Este método debe retornar la lista (ArrayList) de cuotas generada para que sea asignada (o referenciada) al arriendo respectivo.
    }
    
    @Override
    public String toString() {
        return "ArriendoCuota [cantCuotas=" + cantCuotas + "]";
    }

    public void setCantCuotas(int cantCuotas) {
        this.cantCuotas = cantCuotas;
    }

    public int getCantCuotas() {
        return cantCuotas;
    }
}
