package cl.unab.carrent.repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import cl.unab.carrent.model.ArriendoCuota;
import cl.unab.carrent.model.Cliente;
import cl.unab.carrent.model.CuotaArriendo;
import cl.unab.carrent.model.Vehiculo;

/**
 * Persistencia sencilla del sistema. Los archivos se reescriben completos para
 * mantener la implementación apropiada al tamaño de este proyecto académico.
 */
public class CsvRepository {

    private final Path clientesArchivo;
    private final Path vehiculosArchivo;
    private final Path arriendosArchivo;
    private final Path cuotasArchivo;

    public CsvRepository() {
        this(Path.of("data"));
    }

    public CsvRepository(Path carpetaDatos) {
        clientesArchivo = carpetaDatos.resolve("clientes.csv");
        vehiculosArchivo = carpetaDatos.resolve("vehiculos.csv");
        arriendosArchivo = carpetaDatos.resolve("arriendos.csv");
        cuotasArchivo = carpetaDatos.resolve("cuotas.csv");
    }

    public ArrayList<Cliente> cargarClientes() throws IOException {
        ArrayList<Cliente> clientes = new ArrayList<>();
        Map<String, Cliente> unicos = new LinkedHashMap<>();

        for (List<String> fila : leerFilas(clientesArchivo)) {
            if (fila.size() < 3 || esEncabezado(fila, "cedula")) {
                continue;
            }
            try {
                Cliente cliente = new Cliente(fila.get(0), fila.get(1),
                        Boolean.parseBoolean(fila.get(2)));
                unicos.putIfAbsent(cliente.getCedula().toUpperCase(), cliente);
            } catch (IllegalArgumentException ex) {
                System.err.println("Se omitió un cliente inválido del CSV: " + ex.getMessage());
            }
        }
        clientes.addAll(unicos.values());
        return clientes;
    }

    public ArrayList<Vehiculo> cargarVehiculos() throws IOException {
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();
        Map<String, Vehiculo> unicos = new LinkedHashMap<>();

        for (List<String> fila : leerFilas(vehiculosArchivo)) {
            if (fila.size() < 2 || esEncabezado(fila, "patente")) {
                continue;
            }
            try {
                Vehiculo vehiculo = new Vehiculo(fila.get(0), fila.get(1).charAt(0));
                unicos.putIfAbsent(vehiculo.getPatente().toUpperCase(), vehiculo);
            } catch (IllegalArgumentException | IndexOutOfBoundsException ex) {
                System.err.println("Se omitió un vehículo inválido del CSV: " + ex.getMessage());
            }
        }
        vehiculos.addAll(unicos.values());
        return vehiculos;
    }

    public ArrayList<ArriendoCuota> cargarArriendos(
            ArrayList<Cliente> clientes,
            ArrayList<Vehiculo> vehiculos) throws IOException {

        Map<String, Cliente> clientesPorCedula = new LinkedHashMap<>();
        for (Cliente cliente : clientes) {
            clientesPorCedula.put(cliente.getCedula().toUpperCase(), cliente);
        }

        Map<String, Vehiculo> vehiculosPorPatente = new LinkedHashMap<>();
        for (Vehiculo vehiculo : vehiculos) {
            vehiculosPorPatente.put(vehiculo.getPatente().toUpperCase(), vehiculo);
        }

        // El mapa evita recuperar dos veces un identificador repetido.
        Map<Integer, ArriendoCuota> arriendosPorNumero = new LinkedHashMap<>();
        for (List<String> fila : leerFilas(arriendosArchivo)) {
            if (fila.size() < 7 || esEncabezado(fila, "numArriendo")) {
                continue;
            }
            try {
                int numero = Integer.parseInt(fila.get(0));
                Cliente cliente = clientesPorCedula.get(fila.get(5).toUpperCase());
                Vehiculo vehiculo = vehiculosPorPatente.get(fila.get(6).toUpperCase());
                if (cliente == null || vehiculo == null || arriendosPorNumero.containsKey(numero)) {
                    continue;
                }

                ArriendoCuota arriendo = new ArriendoCuota(
                        numero,
                        fila.get(1),
                        Integer.parseInt(fila.get(2)),
                        Integer.parseInt(fila.get(4)),
                        Integer.parseInt(fila.get(3)));
                arriendo.setCliente(cliente);
                arriendo.setVehiculo(vehiculo);
                arriendosPorNumero.put(numero, arriendo);
            } catch (IllegalArgumentException ex) {
                System.err.println("Se omitió un arriendo inválido del CSV: " + ex.getMessage());
            }
        }

        for (List<String> fila : leerFilas(cuotasArchivo)) {
            if (fila.size() < 4 || esEncabezado(fila, "numArriendo")) {
                continue;
            }
            try {
                ArriendoCuota arriendo = arriendosPorNumero.get(Integer.parseInt(fila.get(0)));
                if (arriendo == null) {
                    continue;
                }
                CuotaArriendo cuota = new CuotaArriendo(
                        Integer.parseInt(fila.get(1)),
                        Integer.parseInt(fila.get(2)),
                        Boolean.parseBoolean(fila.get(3)),
                        arriendo);
                arriendo.agregarCuota(cuota);
            } catch (IllegalArgumentException ex) {
                System.err.println("Se omitió una cuota inválida del CSV: " + ex.getMessage());
            }
        }

        return new ArrayList<>(arriendosPorNumero.values());
    }

    public void guardarClientes(ArrayList<Cliente> clientes) throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        lineas.add("cedula,nombre,vigente");
        for (Cliente cliente : clientes) {
            lineas.add(unirCsv(
                    cliente.getCedula(),
                    cliente.getNombre(),
                    Boolean.toString(cliente.getVigente())));
        }
        escribir(clientesArchivo, lineas);
    }

    public void guardarVehiculos(ArrayList<Vehiculo> vehiculos) throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        lineas.add("patente,condicion");
        for (Vehiculo vehiculo : vehiculos) {
            lineas.add(unirCsv(
                    vehiculo.getPatente(),
                    Character.toString(vehiculo.getCondicion())));
        }
        escribir(vehiculosArchivo, lineas);
    }

    public void guardarArriendos(ArrayList<ArriendoCuota> arriendos) throws IOException {
        ArrayList<String> lineasArriendos = new ArrayList<>();
        ArrayList<String> lineasCuotas = new ArrayList<>();
        lineasArriendos.add("numArriendo,fecha,dias,precioDia,cantCuotas,cedula,patente");
        lineasCuotas.add("numArriendo,numCuota,valorCuota,pagada");

        for (ArriendoCuota arriendo : arriendos) {
            lineasArriendos.add(unirCsv(
                    Integer.toString(arriendo.getNumArriendo()),
                    arriendo.getFecArr(),
                    Integer.toString(arriendo.getDiasArriendo()),
                    Integer.toString(arriendo.getPrecioDia()),
                    Integer.toString(arriendo.getCantCuotas()),
                    arriendo.getCliente().getCedula(),
                    arriendo.getVehiculo().getPatente()));

            for (CuotaArriendo cuota : arriendo.getListaCuotas()) {
                lineasCuotas.add(unirCsv(
                        Integer.toString(arriendo.getNumArriendo()),
                        Integer.toString(cuota.getNumCuota()),
                        Integer.toString(cuota.getValorCuota()),
                        Boolean.toString(cuota.isPagada())));
            }
        }

        escribir(arriendosArchivo, lineasArriendos);
        escribir(cuotasArchivo, lineasCuotas);
    }

    private List<List<String>> leerFilas(Path archivo) throws IOException {
        ArrayList<List<String>> filas = new ArrayList<>();
        if (!Files.exists(archivo)) {
            return filas;
        }

        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
            if (linea == null || linea.trim().isEmpty()) {
                continue;
            }
            char separador = linea.indexOf(';') >= 0 && linea.indexOf(',') < 0 ? ';' : ',';
            filas.add(separarCsv(linea.replace("\uFEFF", ""), separador));
        }
        return filas;
    }

    private List<String> separarCsv(String linea, char separador) {
        ArrayList<String> valores = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        boolean entreComillas = false;

        for (int i = 0; i < linea.length(); i++) {
            char caracter = linea.charAt(i);
            if (caracter == '"') {
                if (entreComillas && i + 1 < linea.length() && linea.charAt(i + 1) == '"') {
                    actual.append('"');
                    i++;
                } else {
                    entreComillas = !entreComillas;
                }
            } else if (caracter == separador && !entreComillas) {
                valores.add(actual.toString().trim());
                actual.setLength(0);
            } else {
                actual.append(caracter);
            }
        }
        valores.add(actual.toString().trim());
        return valores;
    }

    private boolean esEncabezado(List<String> fila, String primeraColumna) {
        return !fila.isEmpty() && fila.get(0).equalsIgnoreCase(primeraColumna);
    }

    private String unirCsv(String... valores) {
        ArrayList<String> escapados = new ArrayList<>();
        for (String valor : valores) {
            String seguro = valor == null ? "" : valor;
            if (seguro.contains(",") || seguro.contains("\"") || seguro.contains("\n")) {
                seguro = "\"" + seguro.replace("\"", "\"\"") + "\"";
            }
            escapados.add(seguro);
        }
        return String.join(",", escapados);
    }

    private void escribir(Path archivo, List<String> lineas) throws IOException {
        Files.createDirectories(archivo.getParent());
        Files.write(archivo, lineas, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE);
    }
}
