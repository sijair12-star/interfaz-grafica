class NodoArbol {
    int dato;
    NodoArbol izquierdo, derecho;

    NodoArbol(int dato) {
        this.dato = dato;
        izquierdo = derecho = null;
    }
}

class ArbolBinario {
    NodoArbol raiz;

    ArbolBinario() {
        raiz = null;
    }

    // Insertar un nodo (ordenado como árbol binario de búsqueda)
    NodoArbol insertar(NodoArbol nodo, int dato) {
        if (nodo == null) {
            return new NodoArbol(dato);
        }
        if (dato < nodo.dato) {
            nodo.izquierdo = insertar(nodo.izquierdo, dato);
        } else {
            nodo.derecho = insertar(nodo.derecho, dato);
        }
        return nodo;
    }

    void insertar(int dato) {
        raiz = insertar(raiz, dato);
    }

    // Recorrido en inorden (izquierda - raíz - derecha)
    void inorden(NodoArbol nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inorden(nodo.derecho);
        }
    }

    void mostrarInorden() {
        inorden(raiz);
        System.out.println();
    }
    
}

public class arbol{
public static void main(String args[]){
ArbolBinario arbol = new ArbolBinario();
arbol.insertar(50);
arbol.insertar(30);
arbol.insertar(70);
arbol.insertar(20);
arbol.insertar(40);

System.out.print("Recorrido inorden: ");
arbol.mostrarInorden(); 
// Salida: 20 30 40 50 70

 }
}
