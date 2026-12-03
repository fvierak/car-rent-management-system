package cl.unab.carrent.model;

import java.util.ArrayList;

public class Arriendo {

    private int numArriendo;
    private String fecArr;
    private int diasArriendo;
    // Siguientes variables no aparecen en el diagrama de clases
    private int montoArriendo;
    private ArrayList<CuotaArriendo> listaCuotas;

    // TODO: ¿Debería almacenar el precio diario de cada arriendo?

    // Ojo aqui con precioDia, que no aparece en el diagrama como parte de los argumentos que debe recibir este constructor.
    public Arriendo(int numArriendo, String fecArr, int diasArriendo, int precioDia) {
        
        this.numArriendo = numArriendo;
        this.fecArr = fecArr;
        this.diasArriendo = diasArriendo;
        // precioDia?
        this.montoArriendo = obtenerMontoApagar(precioDia, diasArriendo);
    }

    public int obtenerMontoApagar(int precioDia, int diasArriendo) {
        // Este método calcula y entrega el monto del arriendo instanciado multiplicando el número de días por el precio diario. 
        // Este precio lo indica el usuario una vez que se ingresa un arriendo al sistema.

        return precioDia * diasArriendo;
    }

    public boolean evaluarArriendo(Vehiculo vehiculo, Cliente cliente) {
        // Operación que se ejecuta antes de guardar el arriendo al sistema y valida que el cliente del arriendo esté vigente 
        // y que el vehículo de este mismo arriendo tenga condición D (disponible). 
        // El método retorna un true (si está ok) o false (si no es posible arrendar).

        if (cliente.getVigente() == true && vehiculo.getCondicion() == 'D') {

            return true;
        } else {

            return false;
        }
    }

    @Override
    public String toString() {
        return "Arriendo [numArriendo=" + numArriendo + ", fecArr=" + fecArr + ", diasArriendo=" + diasArriendo
                + ", montoArriendo=" + montoArriendo + ", listaCuotas=" + listaCuotas.toString() + "]";
    }

    // @Override
    // public String toString() {
    //     return "Arriendo [numArriendo=" + numArriendo + ", fecArr=" + fecArr + ", diasArriendo=" + diasArriendo
    //             + ", montoArriendo=" + montoArriendo + "]";
    // }    

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public String getFecArr() {
        return fecArr;
    }
    
    public int getNumArriendo() {
        return numArriendo;
    }

    public int getMontoArriendo() {
        return montoArriendo;
    }

    public ArrayList<CuotaArriendo> getListaCuotas() {
        return listaCuotas;
    }

    public void setDiasArriendo(int diasArriendo) {
        this.diasArriendo = diasArriendo;
    }

    public void setFecArr(String fecArr) {
        this.fecArr = fecArr;
    }

    public void setNumArriendo(int numArriendo) {
        this.numArriendo = numArriendo;
    }

    public void setListaCuotas(ArrayList<CuotaArriendo> listaCuotas) {
        this.listaCuotas = listaCuotas;
    }
}
