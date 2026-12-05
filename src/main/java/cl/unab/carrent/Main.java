package cl.unab.carrent;

import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.Vehiculo;

// Por hacer:
// - Validaciones
// - Mensajes de error
// - GUI
// - Persistencia de datos (No sé si lo piden explicitamente en el enunciado)
// - Me tome libertades modificando el constructor de CuotaArriendo respecto a lo presentado en el diagrama UML del enunciado.


public class Main {
    public static void main(String[] args) {
        // Notas generales:
        // - validación de patente, cedula ?

        // Crear vehiculo y Cliente de prueba
        Vehiculo vehiculo = new Vehiculo("CBWK84", 'D');
        Cliente cliente = new Cliente("17958873-0", "Felipe Viera Klein");

        // Simular arriendo

    }
}