package cl.unab.carrent;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import cl.unab.carrent.model.Arriendo;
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

        int precioDia = 2500;

        // Fecha de hoy en formato usado en Chile
        LocalDate fechaHoy = LocalDate.now();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String fecha = fechaHoy.format(formato);

        // Arriendo
        Arriendo arriendo = new Arriendo(1, fecha, 10);

        

    }
}