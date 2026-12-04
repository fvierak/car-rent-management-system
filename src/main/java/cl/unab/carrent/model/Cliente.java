package cl.unab.carrent.model;

public class Cliente {

    private String cedula;
    private String nombre;
    private boolean vigente;

    public Cliente(String cedula, String nombre) {

        this.cedula = cedula;
        this.nombre = nombre;
        this.vigente = true;
    }

    @Override
    public String toString() {
        return "Cliente [cedula=" + cedula + ", nombre=" + nombre + ", vigente=" + vigente + "]";
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean getVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }
}
