package inventario.estructuras;

/**
 * Elemento de la lista de adyacencia de un vértice: indica un vértice vecino y
 * la distancia en kilómetros que los separa.
 */
public class NodoArista {
    private final NodoVertice destino;
    private final double distancia;
    private final NodoArista siguiente;

    /**
     * @param destino   vértice vecino.
     * @param distancia peso de la arista, en kilómetros.
     * @param siguiente resto de la lista de adyacencia (puede ser null).
     */
    public NodoArista(NodoVertice destino, double distancia, NodoArista siguiente) {
        this.destino = destino;
        this.distancia = distancia;
        this.siguiente = siguiente;
    }

    public NodoVertice getDestino() { return destino; }

    public double getDistancia() { return distancia; }

    public NodoArista getSiguiente() { return siguiente; }
}
