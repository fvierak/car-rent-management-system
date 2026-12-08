package cl.unab.carrent;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.SwingUtilities;

import cl.unab.carrent.model.Arriendo;
import cl.unab.carrent.model.ArriendoCuota;
import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.CuotaArriendo;
import cl.unab.carrent.model.Vehiculo;
import cl.unab.carrent.view.MainView;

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
        SwingUtilities.invokeLater(() ->{
            MainView mainView = new MainView();

            mainView.setVisible(true);
        });

        // ----------------------------------------------
        //                  TEST SIN GUI
        // ----------------------------------------------

        // Crear vehiculo y Cliente de prueba
        // Vehiculo vehiculo = new Vehiculo("CBWK84", 'D');
        // Cliente cliente = new Cliente("17958873-0", "Felipe Viera Klein");

        // // Simular arriendo

        // int precioDia = 2500;

        // // Fecha de hoy en formato usado en Chile
        // LocalDate fechaHoy = LocalDate.now();

        // DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // String fecha = fechaHoy.format(formato);

        // // Arriendo
        // System.out.println("Creando arriendo...");
        // Arriendo arriendo = new Arriendo(1, fecha, 10);

        // // Asignando cliente y vehiculo al arriendo con el que se está trabajando
        // System.out.println("Asignando cliente al arriendo...");
        // arriendo.setCliente(cliente);
        // System.out.println("Asignando vehículo al arriendo...");
        // arriendo.setVehiculo(vehiculo);

        // // Validar el arriendo y obteniendo el montoo a pagar
        // System.out.println("Evaluando arriendo...");
        // arriendo.evaluarArriendo();
        // System.out.println("Obteniendo monto a pagar...");
        // arriendo.obtenerMontoApagar(precioDia);

        // // Continuar con ArriendoCuota y sus métodos
        // int cantcuotas = 6; 

        // System.out.println("Creando cuotas arriendo...");
        // ArriendoCuota arriendoCuota = new ArriendoCuota(arriendo.getNumArriendo(), arriendo.getFecArr(), arriendo.getDiasArriendo(), cantcuotas);

        // // Asignando cliente y vehículo a arriendoCuota
        // arriendoCuota.setCliente(cliente);
        // arriendoCuota.setVehiculo(vehiculo);

        // System.out.println("Ingresando cuotas arriendo...");
        // arriendoCuota.ingresarArriendoConCuota(precioDia);

        // System.out.println("Cuotas generadas: \n" + arriendoCuota.getListaCuotas().toString());

        // // Pagar cuota 1 (index 0)
        // System.out.println("Pagando cuota 1...");
        // arriendoCuota.getListaCuotas().get(0).pagarCuota(1);

        // System.out.println("Estado actual de las cuotas: \n" + arriendoCuota.getListaCuotas().toString());
    }
}