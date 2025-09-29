import java.util.EmptyStackException;
class Nodo {
    int dato;       
    Nodo siguiente; 

 
    Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}


class Pila {
    Nodo cima;

    Pila() {
        this.cima = null;
    }

    void apilar(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
    }

    int desapilar() {
        if (cima == null) throw new EmptyStackException();
        int valor = cima.dato;
        cima = cima.siguiente;
        return valor;
    }

    void mostrar() {
        Nodo actual = cima;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
    public static void main(String args[]){
       Pila pila = new Pila();
        pila.apilar(10);
        pila.apilar(20);
        pila.apilar(30);
        pila.mostrar(); // 30 -> 20 -> 10 -> null
        System.out.println("Desapilado: " + pila.desapilar());


    }

}