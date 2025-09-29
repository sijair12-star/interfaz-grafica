import java.util.*;

class Contenido<T> {
    T valor;
    List<Contenido<T>> adjNodos = new ArrayList<>();

    public Contenido(T valor) {
        this.valor = valor;
    }

    public void addNodoAdyacente(Contenido<T> nodo) {
        adjNodos.add(nodo);
    }

    public T getValorvalor() {
        return valor;
    }

    public List<Contenido<T>> getadjNodos() {
        return adjNodos;
    }
}

class Graph<T> {
    List<Contenido<T>> nodos = new ArrayList<>();

    public Contenido<T> addNodo(T valor) {
        Contenido<T> newNodo = new Contenido<>(valor);
        nodos.add(newNodo);
        return newNodo;
    }

    public void addBorde(Contenido<T> source, Contenido<T> destino) {
        source.addNodoAdyacente(destino);

    }

    public void mostrarGraph() {
        for (Contenido<T> nodo : nodos) {
            System.out.print("Nodo " + nodo.getValorvalor() + " está conectado a: ");
            for (Contenido<T> adjacente : nodo.getadjNodos()) {
                System.out.print(adjacente.getValorvalor() + " ");
            }
            System.out.println();
        }
    }
}

public class graph1 {
    public static void main(String[] args) {
        Graph<String> graph = new Graph<>();

        Contenido<String> nodoA = graph.addNodo("A");
        Contenido<String> nodoB = graph.addNodo("B");
        Contenido<String> nodoC = graph.addNodo("C");
        Contenido<String> nodoD = graph.addNodo("D");

        graph.addBorde(nodoA, nodoB); // A -> B
        graph.addBorde(nodoA, nodoC); // A -> C
        graph.addBorde(nodoB, nodoD); // B -> D
        graph.addBorde(nodoC, nodoD); // C -> D

        graph.mostrarGraph();
    }
}