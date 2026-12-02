package cl.unab.carrent.model;

public class Vehiculo {

    private String patente; 
    private char condicion;

    public Vehiculo(String patente, char condicion) {

        this.patente = patente;
        this.condicion = condicion;
    }
    
    @Override
    public String toString() {
        return "Vehiculo [patente=" + patente + ", condicion=" + condicion + "]";
    }

    public char getCondicion() {
        return condicion;
    }
    public String getPatente() {
        return patente;
    }
    public void setCondicion(char condicion) {
        this.condicion = condicion;
    }
    public void setPatente(String patente) {
        this.patente = patente;
    }
}
