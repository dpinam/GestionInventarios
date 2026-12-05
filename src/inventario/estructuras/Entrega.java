package inventario.estructuras;

/**
 * Resultado de intentar atender al siguiente cliente de la cola. Si no existe
 * un camino hasta su ubicación, la entrega no se realiza y el cliente permanece
 * en la cola.
 */
public class Entrega {
    private final Cliente cliente;
    private final Ruta ruta;

    /**
     * @param cliente siguiente cliente de la cola.
     * @param ruta    camino más corto desde la tienda, o null si está desconectado.
     */
    public Entrega(Cliente cliente, Ruta ruta) {
        this.cliente = cliente;
        this.ruta = ruta;
    }

    public Cliente getCliente() { return cliente; }

    public Ruta getRuta() { return ruta; }

    /** @return true si el cliente fue atendido (había un camino hasta él). */
    public boolean fueRealizada() { return ruta != null; }
}
