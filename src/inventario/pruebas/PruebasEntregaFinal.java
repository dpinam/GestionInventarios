package inventario.pruebas;

import inventario.estructuras.Cliente;
import inventario.estructuras.Entrega;
import inventario.estructuras.GrafoUbicaciones;
import inventario.estructuras.MapaInicial;
import inventario.estructuras.Ruta;
import inventario.estructuras.Tienda;

/**
 * Pruebas de la entrega final: grafo, Dijkstra e integración con la tienda.
 *
 * No utiliza librerías externas.
 */
public class PruebasEntregaFinal {

    public static void main(String[] args) {
        probarVerticesYAristas();
        probarDijkstraEligeElCaminoCorto();
        probarDesconectado();
        probarMapaInicialConectado();
        probarBloqueoDeCliente();

        System.out.println("\nTodas las pruebas de la entrega final finalizaron correctamente.");
    }

    private static GrafoUbicaciones grafo(String... vertices) {
        GrafoUbicaciones g = new GrafoUbicaciones();
        for (String v : vertices) {
            g.agregarVertice(v);
        }
        return g;
    }

    private static void probarVerticesYAristas() {
        GrafoUbicaciones g = grafo("San José", "Heredia");

        comprobar(!g.agregarVertice("  san jose "), "No debe duplicar por tildes o mayúsculas.");
        comprobar(!g.agregarArista("San José", "San José", 1), "No se permiten lazos.");
        comprobar(!g.agregarArista("San José", "Heredia", 0), "La distancia debe ser positiva.");
        comprobar(!g.agregarArista("San José", "Heredia", -2), "No hay distancias negativas.");
        comprobar(!g.agregarArista("San José", "Heredia", Double.NaN), "NaN no es una distancia.");
        comprobar(!g.agregarArista("San José", "Limón", 5), "Ambos vértices deben existir.");
        comprobar(g.agregarArista("San José", "Heredia", 10), "Debe agregar una arista válida.");
        comprobar(!g.agregarArista("Heredia", "San José", 3), "El grafo no dirigido no duplica aristas.");
        comprobar(g.existeArista("Heredia", "San José"), "La arista vale en ambas direcciones.");
        comprobar(g.getCantidadVertices() == 2 && g.getCantidadAristas() == 1, "Conteos incorrectos.");
    }

    private static void probarDijkstraEligeElCaminoCorto() {
        GrafoUbicaciones g = grafo("A", "B", "C", "D");
        g.agregarArista("A", "D", 10); // directo, pero más largo
        g.agregarArista("A", "B", 2);
        g.agregarArista("B", "C", 3);
        g.agregarArista("C", "D", 1);

        Ruta ida = g.calcularRutaMasCorta("A", "D");
        comprobar(ida.describirCamino().equals("A -> B -> C -> D"), "Camino: " + ida.describirCamino());
        comprobar(igual(ida.getDistanciaTotal(), 6), "La distancia debe ser 6.");

        Ruta vuelta = g.calcularRutaMasCorta("D", "A");
        comprobar(igual(vuelta.getDistanciaTotal(), 6), "La distancia es igual en ambas direcciones.");

        Ruta mismo = g.calcularRutaMasCorta("A", "A");
        comprobar(mismo.getParadas().length == 1 && igual(mismo.getDistanciaTotal(), 0),
                "Del origen a sí mismo la distancia es 0.");
    }

    private static void probarDesconectado() {
        GrafoUbicaciones g = grafo("A", "B", "C", "D");
        g.agregarArista("A", "B", 1);
        g.agregarArista("C", "D", 1); // isla separada

        comprobar(g.calcularRutaMasCorta("A", "D") == null, "No hay camino entre componentes.");
        comprobar(g.calcularRutaMasCorta("A", "Z") == null, "Vértice inexistente devuelve null.");
    }

    private static void probarMapaInicialConectado() {
        GrafoUbicaciones g = new GrafoUbicaciones();
        MapaInicial.cargar(g);

        comprobar(g.getCantidadVertices() == 12 && g.getCantidadAristas() == 15, "Mapa inicial incompleto.");
        for (String destino : g.obtenerNombres()) {
            comprobar(g.calcularRutaMasCorta(MapaInicial.UBICACION_TIENDA, destino) != null,
                    "Sin camino hasta " + destino);
        }
    }

    private static void probarBloqueoDeCliente() {
        Tienda tienda = new Tienda("Prueba", "Centro");
        Cliente lejano = new Cliente("Eva", 3, "Isla");
        tienda.registrarCliente(lejano);

        comprobar(tienda.getMapa().existeVertice("Isla"), "La ubicación se agrega automáticamente.");

        Entrega intento = tienda.atenderSiguiente();
        comprobar(!intento.fueRealizada(), "No se atiende a un cliente desconectado.");
        comprobar(tienda.getColaClientes().getTamano() == 1, "El cliente permanece en la cola.");

        tienda.getMapa().agregarArista("Centro", "Isla", 4);
        Entrega entrega = tienda.atenderSiguiente();
        comprobar(entrega.fueRealizada() && entrega.getCliente() == lejano, "Debe atenderse al conectar.");
        comprobar(igual(entrega.getRuta().getDistanciaTotal(), 4), "La distancia debe ser 4.");
        comprobar(tienda.getColaClientes().estaVacia(), "La cola debe quedar vacía.");
        comprobar(tienda.atenderSiguiente() == null, "Sin clientes devuelve null.");
    }

    private static boolean igual(double a, double b) {
        return Math.abs(a - b) < 0.001;
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError("PRUEBA FALLIDA: " + mensaje);
        }
    }
}
