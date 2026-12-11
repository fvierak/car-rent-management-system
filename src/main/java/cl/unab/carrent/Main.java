package cl.unab.carrent;

import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import cl.unab.carrent.model.ArriendoCuota;
import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.Vehiculo;
import cl.unab.carrent.repository.CsvRepository;
import cl.unab.carrent.view.MainView;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CsvRepository repository = new CsvRepository();
            try {
                // Los datos se cargan una sola vez y las mismas listas se comparten.
                ArrayList<Cliente> clientes = repository.cargarClientes();
                ArrayList<Vehiculo> vehiculos = repository.cargarVehiculos();
                ArrayList<ArriendoCuota> arriendos =
                        repository.cargarArriendos(clientes, vehiculos);

                if (vehiculos.isEmpty()) {
                    vehiculos.add(new Vehiculo("ABCD12", 'D'));
                    vehiculos.add(new Vehiculo("EFGH34", 'D'));
                    vehiculos.add(new Vehiculo("IJKL56", 'D'));
                    repository.guardarVehiculos(vehiculos);
                }

                new MainView(clientes, vehiculos, arriendos, repository).setVisible(true);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null,
                        "No fue posible cargar los archivos CSV:\n" + ex.getMessage(),
                        "Error de datos",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
