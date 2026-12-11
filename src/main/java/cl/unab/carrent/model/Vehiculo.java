package cl.unab.carrent.model;

public class Vehiculo {

    private String patente;
    private char condicion;

    public Vehiculo(String patente, char condicion) {
        setPatente(patente);
        setCondicion(condicion);
    }

    public void emitirMensaje(String mensaje, int tipo) {
        MensajesModelo.emitir(getClass(), mensaje, tipo);
    }

    public boolean validarPatente(String patente) {
        return patente != null && !patente.trim().isEmpty();
    }

    public boolean validarCondicion(char condicion) {
        char valor = Character.toUpperCase(condicion);
        return valor == 'D' || valor == 'A';
    }

    @Override
    public String toString() {
        String estado = condicion == 'D' ? "Disponible" : "Arrendado";
        return patente + " - " + estado;
    }

    public char getCondicion() {
        return condicion;
    }

    public String getPatente() {
        return patente;
    }

    public void setCondicion(char condicion) {
        if (!validarCondicion(condicion)) {
            throw new IllegalArgumentException("La condición debe ser D o A.");
        }
        this.condicion = Character.toUpperCase(condicion);
    }

    public void setPatente(String patente) {
        if (!validarPatente(patente)) {
            throw new IllegalArgumentException("La patente es obligatoria.");
        }
        this.patente = patente.trim().toUpperCase();
    }
}
