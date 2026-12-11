package cl.unab.carrent.model;

public class Cliente {

    private String cedula;
    private String nombre;
    private boolean vigente;

    public Cliente(String cedula, String nombre) {
        this(cedula, nombre, true);
    }

    public Cliente(String cedula, String nombre, boolean vigente) {
        setCedula(cedula);
        setNombre(nombre);
        this.vigente = vigente;
    }

    /** Valida el formato habitual de una cédula chilena sin puntos. */
    public boolean validarCedula(String cedula) {
        return cedula != null && cedula.trim().matches("[0-9]{7,8}-[0-9kK]");
    }

    public void emitirMensaje(String mensaje, int tipo) {
        MensajesModelo.emitir(getClass(), mensaje, tipo);
    }

    public boolean validarNombre(String nombre) {
        return nombre != null && !nombre.trim().isEmpty();
    }

    @Override
    public String toString() {
        return nombre + " (" + cedula + ")";
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (!validarCedula(cedula)) {
            throw new IllegalArgumentException("La cédula debe tener el formato 12345678-9.");
        }
        this.cedula = cedula.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!validarNombre(nombre)) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public boolean getVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }
}
