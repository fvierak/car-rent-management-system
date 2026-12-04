package cl.unab.carrent.model;

public class CuotaArriendo {

    private int numCuota;
    private int valorCuota;
    private boolean pagada;
    private final ArriendoCuota arriendoCuota;

    // Nota: Tuve que hacer modificaciones a este constructor con respecto a lo que decía el diagrama UML del enunciado.
        // Para que cada cuota supiera de la existencia de la lista de cuotas en la que se encuentra 
        // y así poder iterar por los elementos (cuotas) de dicha lista.
    public CuotaArriendo(int numCuota, int valorCuota, ArriendoCuota arriendoCuota) {
        
        this.numCuota = numCuota;
        this.valorCuota = valorCuota;
        this.pagada = false;
        this.arriendoCuota = arriendoCuota;
    }

    public boolean pagarCuota(int cuotaApagar) {
        // operación que recibe la cuota a pagar y busca la cuota en la lista respectiva. 
        // Si la encuentra, el método actualiza el atributo pagada con True y retorna un true, 
        // en caso contrario, retorna un false.
        boolean encontrada = false;

        for (CuotaArriendo cuota : this.arriendoCuota.getListaCuotas()) {

            if (cuotaApagar == cuota.numCuota) {
                
                cuota.pagada = true;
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

    public void setValorCuota(int valorCuota) {
        this.valorCuota = valorCuota;
    }

    public int getNumCuota() {
        return numCuota;
    }

    public int getValorCuota() {
        return valorCuota;
    }

    public boolean isPagada() {
        return pagada;
    }
}
