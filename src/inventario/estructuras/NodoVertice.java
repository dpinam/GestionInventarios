package inventario.estructuras;

/**
 * Vértice del grafo de ubicaciones. Los vértices forman una lista enlazada y
 * cada uno guarda el inicio de su propia lista de aristas (lista de adyacencia).
 */
public class NodoVertice {
    private final String nombre;
    private final int indice;
    private NodoArista primeraArista;
    private NodoVertice siguiente;

    /**
     * @param nombre nombre de la ubicación.
     * @param indice posición de inserción (0, 1, 2...), usada por Dijkstra.
     */
    public NodoVertice(String nombre, int indice) {
        this.nombre = nombre;
        this.indice = indice;
    }

    public String getNombre() { return nombre; }

    public int getIndice() { return indice; }

    public NodoArista getPrimeraArista() { return primeraArista; }
    public void setPrimeraArista(NodoArista primeraArista) { this.primeraArista = primeraArista; }

    public NodoVertice getSiguiente() { return siguiente; }
    public void setSiguiente(NodoVertice siguiente) { this.siguiente = siguiente; }
}
