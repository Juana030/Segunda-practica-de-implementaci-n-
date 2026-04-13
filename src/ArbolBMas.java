public class ArbolBMas {

    private NodoArbolBMas raiz;
    private int orden;

    // Constructor
    public ArbolBMas(int orden) {
        this.orden = orden;
        this.raiz = new NodoArbolBMas(true); // inicia como hoja
    }

    // BUSCAR
    public String buscar(int clave) {
        return buscarRecursivo(raiz, clave);
    }

    private String buscarRecursivo(NodoArbolBMas nodo, int clave) {

        int i = 0;

        // Buscar posición de la clave
        while (i < nodo.claves.size() && clave > nodo.claves.get(i)) {
            i++;
        }

        // Si es hoja, buscar valor
        if (nodo.esHoja) {
            if (i < nodo.claves.size() && nodo.claves.get(i) == clave) {
                return nodo.valores.get(i);
            }
            return null;
        }

        // Si no es hoja, bajar al hijo correspondiente
        return buscarRecursivo(nodo.hijos.get(i), clave);
    }

    // INSERTAR
    public void insertar(int clave, String valor) {

        NodoArbolBMas nodo = raiz;

        // Si la raíz está llena, se divide
        if (nodo.claves.size() == orden - 1) {
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(false);
            nuevaRaiz.hijos.add(raiz);

            dividirHijo(nuevaRaiz, 0);
            raiz = nuevaRaiz;
        }

        insertarNoLleno(raiz, clave, valor);
    }

    private void insertarNoLleno(NodoArbolBMas nodo, int clave, String valor) {

        int i = nodo.claves.size() - 1;

        // Caso hoja
        if (nodo.esHoja) {

            // Insertar ordenadamente
            nodo.claves.add(0);
            nodo.valores.add("");

            while (i >= 0 && clave < nodo.claves.get(i)) {
                nodo.claves.set(i + 1, nodo.claves.get(i));
                nodo.valores.set(i + 1, nodo.valores.get(i));
                i--;
            }

            nodo.claves.set(i + 1, clave);
            nodo.valores.set(i + 1, valor);

        } else {

            // Buscar hijo
            while (i >= 0 && clave < nodo.claves.get(i)) {
                i--;
            }
            i++;

            NodoArbolBMas hijo = nodo.hijos.get(i);

            // Si el hijo está lleno → dividir
            if (hijo.claves.size() == orden - 1) {
                dividirHijo(nodo, i);

                if (clave > nodo.claves.get(i)) {
                    i++;
                }
            }

            insertarNoLleno(nodo.hijos.get(i), clave, valor);
        }
    }

    //DIVIDIR NODO
    private void dividirHijo(NodoArbolBMas padre, int indice) {

        NodoArbolBMas hijo = padre.hijos.get(indice);
        NodoArbolBMas nuevo = new NodoArbolBMas(hijo.esHoja);

        int mitad = (orden - 1) / 2;

        // Copiar segunda mitad al nuevo nodo
        for (int j = mitad; j < hijo.claves.size(); j++) {
            nuevo.claves.add(hijo.claves.get(j));

            if (hijo.esHoja) {
                nuevo.valores.add(hijo.valores.get(j));
            }
        }

        // Reducir el nodo original
        while (hijo.claves.size() > mitad) {
            hijo.claves.remove(hijo.claves.size() - 1);
            if (hijo.esHoja) {
                hijo.valores.remove(hijo.valores.size() - 1);
            }
        }

        // Insertar nuevo hijo en el padre
        padre.hijos.add(indice + 1, nuevo);
        padre.claves.add(indice, nuevo.claves.get(0));

        // Enlazar hojas
        if (hijo.esHoja) {
            nuevo.siguiente = hijo.siguiente;
            hijo.siguiente = nuevo;
        }
    }

    //ELIMINAR
    public void eliminar(int clave) {
        eliminarRecursivo(raiz, clave);
    }

    private void eliminarRecursivo(NodoArbolBMas nodo, int clave) {

        int i = 0;

        while (i < nodo.claves.size() && clave > nodo.claves.get(i)) {
            i++;
        }

        if (nodo.esHoja) {
            if (i < nodo.claves.size() && nodo.claves.get(i) == clave) {
                nodo.claves.remove(i);
                nodo.valores.remove(i);
            }
        } else {
            eliminarRecursivo(nodo.hijos.get(i), clave);
        }
    }

    //RANGO
    public void recorrerRango(int claveInicio, int n) {

        NodoArbolBMas nodo = raiz;

        // Bajar hasta hoja
        while (!nodo.esHoja) {
            int i = 0;
            while (i < nodo.claves.size() && claveInicio > nodo.claves.get(i)) {
                i++;
            }
            nodo = nodo.hijos.get(i);
        }

        int contador = 0;

        // Recorrer hojas enlazadas
        while (nodo != null && contador < n) {
            for (int i = 0; i < nodo.claves.size() && contador < n; i++) {
                if (nodo.claves.get(i) >= claveInicio) {
                    System.out.println("Clave: " + nodo.claves.get(i) +
                            " Valor: " + nodo.valores.get(i));
                    contador++;
                }
            }
            nodo = nodo.siguiente;
        }
    }
}