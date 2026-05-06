// ANGIE PORTILLO RAM ID:02233442
// I certify that this submission is my own original work

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        graph.loadVertices("vertices.csv");
        graph.loadEdges("edges.csv");

        System.out.println("CSC329 Assignment 4");
        System.out.println("Graph Algorithms: Dijkstra and Prim");
        System.out.println("-----------------------------------");

        graph.dijkstra("A");
        graph.prim("A");
    }
}