package cl.unab.carrent.model;

import java.util.ArrayList;

public class ArriendoCuota extends Arriendo{

    private int cantCuotas;
    private ArrayList<CuotaArriendo> listaCuotas;
    
    public ArriendoCuota(int numArriendo, String fecArr, int diasArriendo, int cantCuotas) {

        super(numArriendo, fecArr, diasArriendo);
        this.cantCuotas = cantCuotas;
        this.listaCuotas = new ArrayList<>();
        // cliente = this.getCliente();
        // this.ingresarArriendoConCuota(cantCuotas);
    }

    public boolean ingresarArriendoConCuota(int precioDia) {
        // Este método evalúa los datos del arriendo instanciado (invocando la función evaluarArriendo) 
        // retornando true si la operación fue exitosa y false si no lo fue. 
        // En el caso de que la operación sea exitosa, este método automáticamente dejará el vehículo arrendado con condición A 
        // y para aplicar correctamente la relación compuesta entre los objetos arriendo y cuotas, 
        // asignará las cuotas respectivas del arriendo invocando la función generarCuotas().
        System.out.println("Ingresando a función ingresarArriendoConCuota... ");
        // TODO: Guardar info en el sistema

        // Validar cantidad de cuotas
        if (validarCantCuotas(cantCuotas) != true) {

            System.out.println("Cantidad de cuotas no válidas");
            return false;
        }

        // Validar precio diario
        if (validarPrecioDiario(precioDia) != true) {
            
            System.out.println("Precio diario no válido");
            return false;
        }

        if (this.evaluarArriendo() == true) {
            System.out.println("Arriendo válido: Generando cuotas y cambiando condición de vehículo...");
            // Generar las cuotas del arriendo
            this.listaCuotas = this.generarCuotas(precioDia);
            System.out.println("Cuotas generadas.");
            // Cambiar la condición del vehículo
            this.getVehiculo().setCondicion('A');
            System.out.println("Condición de vehiculo: " + this.getVehiculo().getCondicion());
            return true;
        } else {

            System.out.println("Arriendo no válido");
            return false;
        }
    }

    public ArrayList<CuotaArriendo> generarCuotas(int precioDia) {
        // operación que se ejecuta al guardar un arriendo exitoso al sistema, que recibe el precio por día del arriendo 
        // y crea las cuotas según la siguiente especificación:
            // - El número de cada cuota es un correlativo que comienza en 1 y se aumenta en uno para las cuotas siguientes.
            // - El valor de cada cuota es la división entre monto a pagar y cantidad de cuotas.
            // - Todas las cuotas deben quedar inicialmente con pagada igual a False.
            // - Este método debe retornar la lista (ArrayList) de cuotas generada para que sea asignada (o referenciada) al arriendo respectivo.
        
        // TODO: ¿Confirmar si el arriendo fue guardado exitosamente?

        
        // crear array (de cuotasArriendo) donde irán las cuotas -> listaCuotas
        ArrayList<CuotaArriendo> cuotasGeneradas = new ArrayList<>();

        // monto individual de cada cuota
        // TODO: Implementar división de doubles. Se pierde plata dividiendo enteros.
        int montoIndividual = this.obtenerMontoApagar(precioDia) / cantCuotas;

        for (int i = 0; i < cantCuotas; i++) {

            CuotaArriendo cuotaArriendo = new CuotaArriendo(i + 1, montoIndividual, this);
            // cuotaArriendo.setNumCuota(i + 1);
            // cuotaArriendo.setValorCuota(montoIndividual);
            // cuotaArriendo.setPagada(false);

            cuotasGeneradas.add(cuotaArriendo);
        }

        return cuotasGeneradas;
    }

    public boolean validarCantCuotas(int cantCuotas) {
        
        if (cantCuotas < 1 || cantCuotas > 6) {
            return false;
        } else {
            return true;
        }
    }

    public boolean validarPrecioDiario(int precioDia) {

        if (precioDia <= 0) {

            return false;
        } else {

            return true;
        }
    }
    
    @Override
    public String toString() {
        return "ArriendoCuota [cantCuotas=" + cantCuotas + ", listaCuotas=" + listaCuotas.toString() + "]";
    }

    public void setCantCuotas(int cantCuotas) {
        this.cantCuotas = cantCuotas;
    }

    public int getCantCuotas() {
        return cantCuotas;
    }

    public ArrayList<CuotaArriendo> getListaCuotas() {
        return listaCuotas;
    }
}
