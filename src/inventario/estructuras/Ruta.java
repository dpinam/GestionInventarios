package inventario.estructuras;

/**
 * Resultado del algoritmo de Dijkstra: las paradas del camino más corto, en
 * orden, y la distancia total recorrida.
 */
public class Ruta {
    private final String[] paradas;
    private final double distanciaTotal;

    public Ruta(String[] paradas, double distanciaTotal) {
        this.paradas = paradas.clone();
        this.distanciaTotal = distanciaTotal;
    }

    /** @return copia de las ubicaciones del camino, del origen al destino. */
    public String[] getParadas() { return paradas.clone(); }

    /** @return distancia total en kilómetros. */
    public double getDistanciaTotal() { return distanciaTotal; }

    /** @return el camino en una sola línea, por ejemplo "A -> B -> C". */
    public String describirCamino() {
        return String.join(" -> ", paradas);
    }
}
