package cl.unab.carrent.model;

public class Arriendo {

    private int numArriendo;
    private String fecArr;
    private int diasArriendo;

    public Arriendo(int numArriendo, String fecArr, int diasArriendo) {
        this.numArriendo = numArriendo;
        this.fecArr = fecArr;
        this.diasArriendo = diasArriendo;
    }

    private int obtenerMontoApagar(int precioDia) {
        // Este método calcula y entrega el monto del arriendo instanciado multiplicando el número de días por el precio diario. 
        // Este precio lo indica el usuario una vez que se ingresa un arriendo al sistema.
    }

    private boolean evaluarArriendo() {
        // Operación que se ejecuta antes de guardar el arriendo al sistema y valida que el cliente del arriendo esté vigente 
        // y que el vehículo de este mismo arriendo tenga condición D (disponible). 
        // El método retorna un true (si está ok) o false (si no es posible arrendar).
    }

    @Override
    public String toString() {
        return "Arriendo [numArriendo=" + numArriendo + ", fecArr=" + fecArr + ", diasArriendo=" + diasArriendo + "]";
    }

    public int getDiasArriendo() {
        return diasArriendo;
    }

    public String getFecArr() {
        return fecArr;
    }
    
    public int getNumArriendo() {
        return numArriendo;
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
}
