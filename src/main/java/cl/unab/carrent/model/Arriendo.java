package cl.unab.carrent.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Arriendo {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    private int numArriendo;
    private String fecArr;
    private int diasArriendo;
    private Vehiculo vehiculo;
    private Cliente cliente;

    public Arriendo(int numArriendo, String fecArr, int diasArriendo) {
        setNumArriendo(numArriendo);
        setFecArr(fecArr);
        setDiasArriendo(diasArriendo);
    }

    public int obtenerMontoApagar(int precioDia) {
        if (!validarPrecioDiario(precioDia)) {
            throw new IllegalArgumentException("El precio diario debe ser mayor que cero.");
        }
        long monto = (long) precioDia * diasArriendo;
        if (monto > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("El monto del arriendo supera el máximo permitido.");
        }
        return (int) monto;
    }

    public void emitirMensaje(String mensaje, int tipo) {
        MensajesModelo.emitir(getClass(), mensaje, tipo);
    }

    public boolean evaluarArriendo() {
        return cliente != null
                && vehiculo != null
                && cliente.getVigente()
                && vehiculo.getCondicion() == 'D';
    }

    public boolean validarNumeroArriendo(int numero) {
        return numero > 0;
    }

    public boolean validarFechaArriendo(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            return false;
        }
        try {
            LocalDate.parse(fecha.trim(), FORMATO_FECHA);
            return true;
        } catch (DateTimeParseException ex) {
            return false;
        }
    }

    public boolean validarDiasArriendo(int dias) {
        return dias > 0;
    }

    public boolean validarPrecioDiario(int precioDia) {
        return precioDia > 0;
    }

    @Override
    public String toString() {
        String patente = vehiculo == null ? "Sin vehículo" : vehiculo.getPatente();
        return "Arriendo N° " + numArriendo + " - " + fecArr + " - " + patente;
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
        if (!validarDiasArriendo(diasArriendo)) {
            throw new IllegalArgumentException("Los días de arriendo deben ser mayores que cero.");
        }
        this.diasArriendo = diasArriendo;
    }

    public void setFecArr(String fecArr) {
        if (!validarFechaArriendo(fecArr)) {
            throw new IllegalArgumentException("La fecha debe tener el formato dd-MM-aaaa.");
        }
        this.fecArr = fecArr.trim();
    }

    public void setNumArriendo(int numArriendo) {
        if (!validarNumeroArriendo(numArriendo)) {
            throw new IllegalArgumentException("El número de arriendo debe ser mayor que cero.");
        }
        this.numArriendo = numArriendo;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
}
