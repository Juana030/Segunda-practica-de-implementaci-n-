import java.util.ArrayList;
import java.util.List;

// Clase que representa un nodo del árbol B+
public class NodoArbolBMas {

    List<Integer> claves;      // Claves del nodo
    List<String> valores;      // Valores solo en hojas
    List<NodoArbolBMas> hijos; // Hijos solo en nodos internos

    boolean esHoja;            // Indica si es hoja
    NodoArbolBMas siguiente;   // Apunta a la siguiente hoja (para recorrido)

    // Constructor
    public NodoArbolBMas(boolean esHoja) {
        this.esHoja = esHoja;
        this.claves = new ArrayList<>();
        this.valores = new ArrayList<>();
        this.hijos = new ArrayList<>();
        this.siguiente = null;
    }
}