package cl.unab.carrent.model;

public class Arriendo {

    private int numArriendo;
    private String fecArr;
    private int diasArriendo;

    private Vehiculo vehiculo;
    private Cliente cliente;

    // TODO: ¿Debería almacenar el precio diario de cada arriendo?

    // Ojo aqui con precioDia, que no aparece en el diagrama como parte de los argumentos que debe recibir este constructor.
    // Aqui antes había puesto Vehiculo vehiculo y Cliente cliente como argumentos del constructor. 
    // Lo borré para hacerlo calzar con el diagrama UML. 
    public Arriendo(int numArriendo, String fecArr, int diasArriendo) {
        
        if (evaluarArriendo()){

            this.numArriendo = numArriendo;
            this.fecArr = fecArr;
            this.diasArriendo = diasArriendo;
            System.out.println("Arriendo válido.");
        } else {
            System.out.println("Arriendo no válido");
        }
    }

    public int obtenerMontoApagar(int precioDia) {
        // Este método calcula y entrega el monto del arriendo instanciado multiplicando el número de días por el precio diario. 
        // Este precio lo indica el usuario una vez que se ingresa un arriendo al sistema.

        return precioDia * diasArriendo;
    }

    public boolean evaluarArriendo() {
        // Operación que se ejecuta antes de guardar el arriendo al sistema y valida que el cliente del arriendo esté vigente 
        // y que el vehículo de este mismo arriendo tenga condición D (disponible). 
        // El método retorna un true (si está ok) o false (si no es posible arrendar).

        if (cliente.getVigente() == true && vehiculo.getCondicion() == 'D') {

            return true;
        } else if (cliente.getVigente() == false) {

            System.out.println("Cliente no se encuentra vigente.");
            return false;
        } else if (vehiculo.getCondicion() != 'D') {

            System.out.println("Vehículo no se encuentra disponible.");
            return false;
        }
        
        return false;
    }

    @Override
    public String toString() {
        return "Arriendo [numArriendo=" + numArriendo + ", fecArr=" + fecArr + ", diasArriendo=" + diasArriendo
                + ", vehiculo=" + vehiculo.toString() + ", cliente=" + cliente.toString() + "]";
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

    public Cliente getCliente() {
        return cliente;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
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
