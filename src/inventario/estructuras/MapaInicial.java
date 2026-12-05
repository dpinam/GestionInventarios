package inventario.estructuras;

/**
 * Mapa básico con el que arranca el programa: cantones del Gran Área
 * Metropolitana de Costa Rica. Las distancias son aproximadas e ilustrativas.
 */
public final class MapaInicial {

    /** Ubicación donde se encuentra la tienda. */
    public static final String UBICACION_TIENDA = "San José";

    private MapaInicial() {
        // Clase de utilidad: no se instancia.
    }

    /** Carga las ubicaciones y las distancias iniciales en el grafo indicado. */
    public static void cargar(GrafoUbicaciones mapa) {
        String[] ubicaciones = {
            UBICACION_TIENDA, "San Pedro", "Curridabat", "Guadalupe", "Moravia", "Tibás",
            "Heredia", "Alajuela", "Escazú", "Santa Ana", "Desamparados", "Cartago"
        };
        for (String ubicacion : ubicaciones) {
            mapa.agregarVertice(ubicacion);
        }

        mapa.agregarArista(UBICACION_TIENDA, "San Pedro", 3.0);
        mapa.agregarArista(UBICACION_TIENDA, "Guadalupe", 3.5);
        mapa.agregarArista(UBICACION_TIENDA, "Tibás", 4.0);
        mapa.agregarArista(UBICACION_TIENDA, "Escazú", 7.0);
        mapa.agregarArista(UBICACION_TIENDA, "Desamparados", 4.5);
        mapa.agregarArista("San Pedro", "Curridabat", 3.0);
        mapa.agregarArista("San Pedro", "Guadalupe", 2.5);
        mapa.agregarArista("Guadalupe", "Moravia", 2.0);
        mapa.agregarArista("Moravia", "Tibás", 3.5);
        mapa.agregarArista("Tibás", "Heredia", 7.5);
        mapa.agregarArista("Heredia", "Alajuela", 11.0);
        mapa.agregarArista("Escazú", "Santa Ana", 5.5);
        mapa.agregarArista("Santa Ana", "Alajuela", 14.0);
        mapa.agregarArista("Desamparados", "Curridabat", 6.0);
        mapa.agregarArista("Curridabat", "Cartago", 16.0);
    }
}
