package inventario.estructuras;

import java.text.Normalizer;
import java.util.Locale;

/**
 * Grafo ponderado y no dirigido de ubicaciones, representado con listas de
 * adyacencia enlazadas. Cada vértice es una ubicación y el peso de cada arista
 * es la distancia en kilómetros entre sus extremos.
 *
 * Los nombres se comparan sin distinguir mayúsculas, tildes ni espacios
 * repetidos, para que "San José" y "san jose" sean la misma ubicación.
 *
 * Complejidad: agregar vértices o aristas es O(V + E); el algoritmo de Dijkstra
 * es O(V^2 + E), siendo V los vértices y E las aristas.
 */
public class GrafoUbicaciones {
    private NodoVertice primero;
    private NodoVertice ultimo;
    private int cantidadVertices;
    private int cantidadAristas;

    /**
     * Agrega una ubicación al grafo.
     *
     * @param nombre nombre de la ubicación (no vacío).
     * @return true si se agregó; false si ya existía.
     * @throws IllegalArgumentException si el nombre está vacío.
     */
    public boolean agregarVertice(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la ubicación es obligatorio.");
        }
        if (existeVertice(nombre)) {
            return false;
        }

        NodoVertice nuevo = new NodoVertice(limpiar(nombre), cantidadVertices);
        if (primero == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        cantidadVertices++;
        return true;
    }

    /**
     * Une dos ubicaciones existentes. Como el grafo es no dirigido, la arista se
     * registra en la lista de adyacencia de ambos extremos con el mismo peso.
     * Los pesos son estáticos: no se permite redefinir una arista existente.
     *
     * @return true si se agregó; false si algún vértice no existe, ambos son el
     *         mismo, la distancia no es un número positivo o ya estaban unidos.
     */
    public boolean agregarArista(String nombreA, String nombreB, double distancia) {
        NodoVertice a = buscarVertice(nombreA);
        NodoVertice b = buscarVertice(nombreB);

        if (a == null || b == null || a == b || !(distancia > 0)
                || Double.isInfinite(distancia) || sonVecinos(a, b)) {
            return false;
        }

        a.setPrimeraArista(new NodoArista(b, distancia, a.getPrimeraArista()));
        b.setPrimeraArista(new NodoArista(a, distancia, b.getPrimeraArista()));
        cantidadAristas++;
        return true;
    }

    /** @return true si la ubicación ya está en el grafo. */
    public boolean existeVertice(String nombre) {
        return buscarVertice(nombre) != null;
    }

    /** @return true si hay una arista directa entre las dos ubicaciones. */
    public boolean existeArista(String nombreA, String nombreB) {
        NodoVertice a = buscarVertice(nombreA);
        NodoVertice b = buscarVertice(nombreB);
        return a != null && b != null && sonVecinos(a, b);
    }

    public int getCantidadVertices() { return cantidadVertices; }

    public int getCantidadAristas() { return cantidadAristas; }

    /** @return los nombres de las ubicaciones en orden de inserción. */
    public String[] obtenerNombres() {
        String[] nombres = new String[cantidadVertices];
        for (NodoVertice v = primero; v != null; v = v.getSiguiente()) {
            nombres[v.getIndice()] = v.getNombre();
        }
        return nombres;
    }

    /**
     * Calcula el camino más corto con el algoritmo de Dijkstra.
     *
     * @param origen  ubicación de partida.
     * @param destino ubicación de llegada.
     * @return la ruta más corta, o null si algún vértice no existe o no hay
     *         ningún camino entre ellos.
     */
    public Ruta calcularRutaMasCorta(String origen, String destino) {
        NodoVertice inicio = buscarVertice(origen);
        NodoVertice fin = buscarVertice(destino);
        if (inicio == null || fin == null) {
            return null;
        }

        NodoVertice[] vertices = new NodoVertice[cantidadVertices];
        for (NodoVertice v = primero; v != null; v = v.getSiguiente()) {
            vertices[v.getIndice()] = v;
        }

        double[] distancia = new double[cantidadVertices];
        int[] anterior = new int[cantidadVertices];
        boolean[] visitado = new boolean[cantidadVertices];
        for (int i = 0; i < cantidadVertices; i++) {
            distancia[i] = Double.POSITIVE_INFINITY;
            anterior[i] = -1;
        }
        distancia[inicio.getIndice()] = 0;

        int actual = inicio.getIndice();
        while (actual != -1 && actual != fin.getIndice()) {
            visitado[actual] = true;

            // Relajación: ¿pasar por "actual" acorta el camino a algún vecino?
            for (NodoArista a = vertices[actual].getPrimeraArista(); a != null; a = a.getSiguiente()) {
                int vecino = a.getDestino().getIndice();
                double candidata = distancia[actual] + a.getDistancia();
                if (!visitado[vecino] && candidata < distancia[vecino]) {
                    distancia[vecino] = candidata;
                    anterior[vecino] = actual;
                }
            }
            actual = masCercanoSinVisitar(distancia, visitado);
        }

        if (actual == -1) {
            return null; // el destino está desconectado del origen
        }
        return construirRuta(vertices, anterior, fin.getIndice(), distancia[fin.getIndice()]);
    }

    /** @return texto con cada ubicación y sus conexiones directas. */
    public String generarMapa() {
        StringBuilder mapa = new StringBuilder();
        for (NodoVertice v = primero; v != null; v = v.getSiguiente()) {
            mapa.append(String.format("%-18s: ", v.getNombre()));
            if (v.getPrimeraArista() == null) {
                mapa.append("(sin conexiones)");
            }
            for (NodoArista a = v.getPrimeraArista(); a != null; a = a.getSiguiente()) {
                mapa.append(String.format("%s (%.1f km)", a.getDestino().getNombre(), a.getDistancia()));
                if (a.getSiguiente() != null) {
                    mapa.append(", ");
                }
            }
            mapa.append(System.lineSeparator());
        }
        return mapa.toString();
    }

    /** @return índice no visitado con menor distancia finita, o -1 si no queda ninguno. */
    private int masCercanoSinVisitar(double[] distancia, boolean[] visitado) {
        int mejor = -1;
        for (int i = 0; i < distancia.length; i++) {
            if (!visitado[i] && distancia[i] != Double.POSITIVE_INFINITY
                    && (mejor == -1 || distancia[i] < distancia[mejor])) {
                mejor = i;
            }
        }
        return mejor;
    }

    /** Recorre los predecesores desde el destino y arma la ruta en orden. */
    private Ruta construirRuta(NodoVertice[] vertices, int[] anterior, int destino, double total) {
        int largo = 0;
        for (int i = destino; i != -1; i = anterior[i]) {
            largo++;
        }

        String[] paradas = new String[largo];
        int posicion = largo - 1;
        for (int i = destino; i != -1; i = anterior[i]) {
            paradas[posicion--] = vertices[i].getNombre();
        }
        return new Ruta(paradas, total);
    }

    private NodoVertice buscarVertice(String nombre) {
        if (nombre == null) {
            return null;
        }
        String buscado = clave(nombre);
        for (NodoVertice v = primero; v != null; v = v.getSiguiente()) {
            if (clave(v.getNombre()).equals(buscado)) {
                return v;
            }
        }
        return null;
    }

    private boolean sonVecinos(NodoVertice a, NodoVertice b) {
        for (NodoArista arista = a.getPrimeraArista(); arista != null; arista = arista.getSiguiente()) {
            if (arista.getDestino() == b) {
                return true;
            }
        }
        return false;
    }

    /** Quita espacios sobrantes del nombre. */
    private static String limpiar(String nombre) {
        return nombre.trim().replaceAll("\\s+", " ");
    }

    /** Forma normalizada del nombre, usada solo para comparar. */
    private static String clave(String nombre) {
        return Normalizer.normalize(limpiar(nombre), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT);
    }
}
