package cl.unab.carrent.model;

public class CuotaArriendo {

    private int numCuota;
    private int valorCuota;
    private boolean pagada;

    public CuotaArriendo() {

    }

    public boolean pagarCuota(Arriendo arriendo, int cuotaApagar) {
        // operación que recibe la cuota a pagar y busca la cuota en la lista respectiva. 
        // Si la encuentra, el método actualiza el atributo pagada con True y retorna un true, 
        // en caso contrario, retorna un false.
        boolean encontrada = false;

        for (CuotaArriendo cuota : arriendo.getListaCuotas()) {

            if (cuotaApagar == cuota.numCuota) {
                
                cuota.setPagada(true);
                encontrada = true;

                return true;
            }
        }

        if (encontrada == false) {
            
            System.out.println("Cuota no encontrada");
        }

        return false;
    }

    @Override
    public String toString() {
        return "CuotaArriendo [numCuota=" + numCuota + ", valorCuota=" + valorCuota + ", pagada=" + pagada + "]";
    }

    public void setNumCuota(int numCuota) {
        this.numCuota = numCuota;
    }

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }

    public void setValorCuota(int valorCuota) {
        this.valorCuota = valorCuota;
    }

    public int getNumCuota() {
        return numCuota;
    }

    public int getValorCuota() {
        return valorCuota;
    }
}
