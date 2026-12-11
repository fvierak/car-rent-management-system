package cl.unab.carrent.model;

import java.util.ArrayList;

public class ArriendoCuota extends Arriendo {

    private int cantCuotas;
    private int precioDia;
    private ArrayList<CuotaArriendo> listaCuotas;

    public ArriendoCuota(int numArriendo, String fecArr, int diasArriendo, int cantCuotas) {
        this(numArriendo, fecArr, diasArriendo, cantCuotas, 0);
    }

    // Constructor usado también al reconstruir un arriendo desde los CSV.
    public ArriendoCuota(int numArriendo, String fecArr, int diasArriendo,
            int cantCuotas, int precioDia) {
        super(numArriendo, fecArr, diasArriendo);
        setCantCuotas(cantCuotas);
        if (precioDia < 0) {
            throw new IllegalArgumentException("El precio diario no puede ser negativo.");
        }
        this.precioDia = precioDia;
        this.listaCuotas = new ArrayList<>();
    }

    public boolean ingresarArriendoConCuota(int precioDia) {
        if (!validarCantCuotas(cantCuotas) || !validarPrecioDiario(precioDia)
                || !evaluarArriendo()) {
            return false;
        }

        // Generar primero deja el arriendo intacto si el monto supera el rango.
        ArrayList<CuotaArriendo> cuotasGeneradas = generarCuotas(precioDia);
        this.precioDia = precioDia;
        this.listaCuotas = cuotasGeneradas;
        getVehiculo().setCondicion('A');
        return true;
    }

    public ArrayList<CuotaArriendo> generarCuotas(int precioDia) {
        if (!validarCantCuotas(cantCuotas) || !validarPrecioDiario(precioDia)) {
            throw new IllegalArgumentException("Cantidad de cuotas o precio diario no válido.");
        }

        ArrayList<CuotaArriendo> cuotasGeneradas = new ArrayList<>();
        int montoTotal = obtenerMontoApagar(precioDia);
        int valorBase = montoTotal / cantCuotas;
        int resto = montoTotal % cantCuotas;

        // El resto se distribuye para que la suma de cuotas sea exactamente el total.
        for (int i = 0; i < cantCuotas; i++) {
            int valorCuota = valorBase + (i < resto ? 1 : 0);
            cuotasGeneradas.add(new CuotaArriendo(i + 1, valorCuota, this));
        }
        return cuotasGeneradas;
    }

    public boolean validarCantCuotas(int cantCuotas) {
        return cantCuotas >= 1 && cantCuotas <= 6;
    }

    @Override
    public boolean validarPrecioDiario(int precioDia) {
        return precioDia > 0;
    }

    public void agregarCuota(CuotaArriendo cuota) {
        if (cuota != null) {
            listaCuotas.add(cuota);
        }
    }

    public void setCantCuotas(int cantCuotas) {
        if (!validarCantCuotas(cantCuotas)) {
            throw new IllegalArgumentException("La cantidad de cuotas debe estar entre 1 y 6.");
        }
        this.cantCuotas = cantCuotas;
    }

    public int getCantCuotas() {
        return cantCuotas;
    }

    public int getPrecioDia() {
        return precioDia;
    }

    public ArrayList<CuotaArriendo> getListaCuotas() {
        return listaCuotas;
    }

    @Override
    public String toString() {
        String patente = getVehiculo() == null ? "Sin vehículo" : getVehiculo().getPatente();
        return "N° " + getNumArriendo() + " · " + getFecArr() + " · " + patente
                + " · " + cantCuotas + (cantCuotas == 1 ? " cuota" : " cuotas");
    }
}
