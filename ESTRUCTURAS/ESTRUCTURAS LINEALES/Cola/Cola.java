class Cola {
    Nodo frente, fin;

    Cola() {
        frente = fin = null;
    }

    void encolar(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (fin == null) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    int desencolar() {
        if (frente == null) throw new RuntimeException("Cola vacía");
        int valor = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        return valor;
    }

    void mostrar() {
        Nodo actual = frente;
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
    public static void main(String args[]){
        Cola cola = new Cola();
        cola.encolar(100);
        cola.encolar(200);
        cola.encolar(300);
        cola.mostrar(); // 100 -> 200 -> 300 -> null
        System.out.println("Desencolado: " + cola.desencolar());

    }
}