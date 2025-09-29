class Nodo {
    int dato;       
    Nodo siguiente; 

 
    Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

class ListaEnlazada {
    Nodo cabeza;

  
    ListaEnlazada() {
        this.cabeza = null;
    }


    void agregar(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = nuevo; 
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente; 
            }
            actual.siguiente = nuevo;
        }
    }

   
    void mostrar() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
}

public class ListaEnlazada1{
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();

        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(30);

        lista.mostrar(); 
        // Salida: 10 -> 20 -> 30 -> null
    }
}

