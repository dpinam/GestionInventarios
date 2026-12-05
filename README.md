# Gestión de Inventarios — Entrega final

Universidad CENFOTEC · SOFT-10 Estructuras de Datos · SCV3 · C3-2026

Aplicación de consola en Java para gestionar una tienda en línea. La entrega final parte del
segundo avance (inventario en un **árbol binario de búsqueda**, **cola de clientes con prioridad** y
carrito por cliente) y agrega la **búsqueda de caminos de entrega óptimos** con un **grafo ponderado
no dirigido** y el algoritmo de **Dijkstra**.

## Estructura del proyecto

```
GestionInventarios/
├── imagenes/                          # Imágenes de los productos
├── docs/                              # Notas de integración del primer avance
└── src/inventario/
    ├── Main.java                      # menu() de consola y rutina main()
    ├── estructuras/
    │   ├── Producto.java              # Entidad Producto (primer avance)
    │   ├── Nodo.java                  # Nodo de la lista enlazada (primer avance)
    │   ├── ListaProductos.java        # Lista enlazada: carrito de cada Cliente
    │   ├── NodoArbol.java             # Nodo del árbol binario de búsqueda
    │   ├── ArbolProductos.java        # ABB de productos (llave: nombre) = inventario
    │   ├── Cliente.java               # Cliente: nombre, prioridad (1-3) y carrito
    │   ├── NodoCliente.java           # Nodo de la cola de clientes
    │   ├── ColaClientes.java          # Cola de prioridad de clientes
    │   ├── GrafoUbicaciones.java      # Grafo ponderado no dirigido + Dijkstra
    │   ├── NodoVertice.java           # Vértice (ubicación) del grafo
    │   ├── NodoArista.java            # Elemento de la lista de adyacencia
    │   ├── MapaInicial.java           # Mapa básico cargado al arrancar
    │   ├── Ruta.java                  # Camino más corto y su distancia
    │   ├── Entrega.java               # Resultado de atender a un cliente
    │   └── Tienda.java                # Integra inventario, cola y mapa
    └── pruebas/
        ├── PruebasListaProductos.java # Pruebas del primer avance
        ├── PruebasSegundoAvance.java  # Pruebas de árbol, cola, cliente y tienda
        └── PruebasEntregaFinal.java   # Pruebas de grafo, Dijkstra y entregas
```

## Cómo se integran las estructuras de datos

| Clase | Estructura | Rol |
|-------|-----------|-----|
| `ArbolProductos` | Árbol binario de búsqueda (llave = nombre del `Producto`) | Inventario de la `Tienda`. Insertar, buscar y eliminar en O(h); recorrido in-orden para listar alfabéticamente |
| `ColaClientes` | Cola de prioridad sobre lista enlazada | Clientes en espera. Atiende primero la prioridad más alta; en empate, quien esté más cerca del frente |
| `ListaProductos` | Lista enlazada simple | `carrito` de cada `Cliente` |
| `GrafoUbicaciones` | Grafo ponderado no dirigido con listas de adyacencia | Mapa de entregas. Los pesos son distancias en km, estáticas e iguales en ambos sentidos |
| `Tienda` | — | Tiene el inventario, la cola y el mapa, además de su propia `ubicacion` |

Prioridades: **1** cliente básico · **2** afiliado a la tienda · **3** premium.

## Entregas y camino más corto

- Al arrancar se carga un mapa básico de 12 ubicaciones y 15 conexiones del Gran Área Metropolitana
  (distancias aproximadas, solo ilustrativas). La tienda está en **San José**.
- Cada `Cliente` tiene una `ubicacion`. Al entrar en la `ColaClientes` (mediante
  `Tienda.registrarCliente`), esa ubicación se agrega como vértice si no existía.
- Al atender, se imprime la factura junto con el camino más corto desde la tienda y su distancia.
- Si la ubicación del cliente está desconectada de la tienda, **no se le atiende** y permanece al
  frente de la cola hasta que exista un camino (el programa ofrece crear la conexión en ese momento).
- Dijkstra se implementa sobre arreglos: O(V² + E).

## Opciones del menú

| # | Opción |
|---|--------|
| 1 | Agregar producto al inventario (árbol) |
| 2 | Ver inventario en orden alfabético |
| 3 | Buscar un producto |
| 4 | Modificar un producto (Enter conserva el valor actual) |
| 5 | Agregar imagen a un producto |
| 6 | Eliminar un producto (con confirmación) |
| 7 | Registrar cliente: nombre, prioridad, ubicación y carrito |
| 8 | Ver la cola de clientes en el orden de atención |
| 9 | Atender al siguiente cliente: factura y ruta de entrega |
| 10 | Ver el mapa de ubicaciones |
| 11 | Agregar una ubicación (vértice) |
| 12 | Agregar una conexión entre ubicaciones (arista) |
| 13 | Consultar la ruta más corta desde la tienda |
| 14 | Cargar productos y clientes de ejemplo |
| 0 | Salir |

El menú valida números, precios no negativos, fechas dd/mm/aaaa, nombres duplicados, existencias,
imágenes existentes y distancias mayores que cero. Los nombres de ubicaciones no distinguen
mayúsculas ni tildes. Un cliente con el carrito vacío no se agrega a la cola.

**Demostración rápida:** opción 14, luego opción 9 cuatro veces. El cuarto cliente (Puriscal) está
desconectado a propósito: conéctelo y vuelva a atenderlo.

## Cómo ejecutar

**IntelliJ IDEA / NetBeans / VS Code:** abrir la carpeta del proyecto, marcar `src` como carpeta de
fuentes y ejecutar `inventario.Main`. El directorio de trabajo debe ser la raíz del proyecto para que
el programa encuentre la carpeta `imagenes/`.

**Terminal:**
```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out inventario.Main                              # programa
java -cp out inventario.pruebas.PruebasListaProductos     # pruebas primer avance
java -cp out inventario.pruebas.PruebasSegundoAvance      # pruebas segundo avance
java -cp out inventario.pruebas.PruebasEntregaFinal       # pruebas entrega final
```
