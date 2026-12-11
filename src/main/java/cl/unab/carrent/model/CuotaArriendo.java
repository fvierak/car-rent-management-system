package cl.unab.carrent.model;

public class CuotaArriendo {

    private int numCuota;
    private int valorCuota;
    private boolean pagada;
    private final ArriendoCuota arriendoCuota;

    public CuotaArriendo(int numCuota, int valorCuota, ArriendoCuota arriendoCuota) {
        this(numCuota, valorCuota, false, arriendoCuota);
    }

    /** Constructor usado al recuperar una cuota que ya puede estar pagada. */
    public CuotaArriendo(int numCuota, int valorCuota, boolean pagada,
            ArriendoCuota arriendoCuota) {
        if (arriendoCuota == null) {
            throw new IllegalArgumentException("La cuota debe pertenecer a un arriendo.");
        }
        setNumCuota(numCuota);
        setValorCuota(valorCuota);
        setPagada(pagada);
        this.arriendoCuota = arriendoCuota;
    }

    /** Paga la cuota indicada dentro del arriendo y evita volver a pagarla. */
    public boolean pagarCuota(int cuotaApagar) {
        for (CuotaArriendo cuota : arriendoCuota.getListaCuotas()) {
            if (cuota.getNumCuota() == cuotaApagar) {
                if (cuota.isPagada()) {
                    return false;
                }
                cuota.pagada = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Cuota " + numCuota + " - $" + valorCuota
                + (pagada ? " - Pagada" : " - Pendiente");
    }

    public void emitirMensaje(String mensaje, int tipo) {
        MensajesModelo.emitir(getClass(), mensaje, tipo);
    }

    public boolean validarNumCuota(int numCuota) {
        return numCuota >= 1;
    }

    public boolean validarValorCuota(int valorCuota) {
        return valorCuota >= 0;
    }

    public void setNumCuota(int numCuota) {
        if (!validarNumCuota(numCuota)) {
            throw new IllegalArgumentException("El número de cuota debe ser mayor que cero.");
        }
        this.numCuota = numCuota;
    }

    public void setValorCuota(int valorCuota) {
        if (!validarValorCuota(valorCuota)) {
            throw new IllegalArgumentException("El valor de la cuota no puede ser negativo.");
        }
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

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }
}
