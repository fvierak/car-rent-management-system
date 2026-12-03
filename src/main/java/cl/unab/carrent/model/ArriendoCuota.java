package cl.unab.carrent.model;

import java.util.ArrayList;

public class ArriendoCuota {

    private int cantCuotas;
    // fechaArriendo;
    // numArriendo;
    // precioDia;
    
    public ArriendoCuota(Arriendo arriendo, int cantCuotas) {

        int numArriendo = arriendo.getNumArriendo();
        String fechaArriendo = arriendo.getFecArr();
        int dias = arriendo.getDiasArriendo();
        this.cantCuotas = cantCuotas;
    }

    public boolean ingresarArriendoConCuota(Arriendo arriendo, Vehiculo vehiculo, Cliente cliente, int precioDia) {
        // Este método evalúa los datos del arriendo instanciado (invocando la función evaluarArriendo) 
        // retornando true si la operación fue exitosa y false si no lo fue. 
        // En el caso de que la operación sea exitosa, este método automáticamente dejará el vehículo arrendado con condición A 
        // y para aplicar correctamente la relación compuesta entre los objetos arriendo y cuotas, 
        // asignará las cuotas respectivas del arriendo invocando la función generarCuotas().

        // TODO: Guardar info en el sistema

        if (arriendo.evaluarArriendo(vehiculo, cliente) == true) {

            vehiculo.setCondicion('A');
            arriendo.setListaCuotas(generarCuotas(arriendo, precioDia, cantCuotas));
            
            return true;
        } else {

            return false;
        }
    }

    public ArrayList<CuotaArriendo> generarCuotas(Arriendo arriendo, int precioDia, int cantCuotas) {
        // operación que se ejecuta al guardar un arriendo exitoso al sistema, que recibe el precio por día del arriendo 
        // y crea las cuotas según la siguiente especificación:
            // - El número de cada cuota es un correlativo que comienza en 1 y se aumenta en uno para las cuotas siguientes.
            // - El valor de cada cuota es la división entre monto a pagar y cantidad de cuotas.
            // - Todas las cuotas deben quedar inicialmente con pagada igual a False.
            // - Este método debe retornar la lista (ArrayList) de cuotas generada para que sea asignada (o referenciada) al arriendo respectivo.
        
        // TODO: ¿Confirmar si el arriendo fue guardado exitosamente?

        CuotaArriendo cuotaArriendo = new CuotaArriendo();

        // crear array (de cuotasArriendo) donde irán las cuotas -> listaCuotas
        ArrayList<CuotaArriendo> listaCuotas = new ArrayList<>();

        // monto individual de cada cuota
        int montoIndividual = arriendo.getMontoArriendo();

        for (int i = 0; i < cantCuotas; i++) {

            cuotaArriendo.setNumCuota(i + 1);
            cuotaArriendo.setValorCuota(montoIndividual);
            cuotaArriendo.setPagada(false);

            listaCuotas.add(cuotaArriendo);
        }
        // Este método no asigna la lista de cuotas a arriendo
        // arriendo.setListaCuotas(listaCuotas);
        return listaCuotas;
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
