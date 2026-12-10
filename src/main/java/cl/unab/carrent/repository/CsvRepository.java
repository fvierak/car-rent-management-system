package cl.unab.carrent.repository;

import java.util.ArrayList;

public class CsvRepository {

    public ArrayList<Cliente> cargarClientes() {
        // Leer clientes.csv
    }

    public ArrayList<Vehiculo> cargarVehiculos() {
        // Leer vehiculos.csv
    }

    public ArrayList<ArriendoCuota> cargarArriendos(
        ArrayList<Cliente> clientes,
        ArrayList<Vehiculo> vehiculos
    ) {
        // Leer arriendos.csv y cuotas.csv
    }

    public void guardarClientes(ArrayList<Cliente> clientes) {
        // Escribir clientes.csv
    }

    public void guardarVehiculos(ArrayList<Vehiculo> vehiculos) {
        // Escribir vehiculos.csv
    }

    public void guardarArriendos(
        ArrayList<ArriendoCuota> arriendos
    ) {
        // Escribir arriendos.csv y cuotas.csv
    }
}
