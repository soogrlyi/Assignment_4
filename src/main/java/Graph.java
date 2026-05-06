// ANGIE PORTILLO RAM ID:02233442
// I certify that this submission is my own original work with the assistance of ChatGPT on Graph.java
// I used ChatGPT to assist me with dijkstra related classes + methods

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Graph {
    private Map<String, Vertex> vertices;

    public Graph() {
        vertices = new HashMap<>();
    }

    public void addVertex(String id, String name) {
        vertices.put(id, new Vertex(id, name));
    }

    public void addEdge(String sourceId, String destinationId, int weight) {
        Vertex source = vertices.get(sourceId);
        Vertex destination = vertices.get(destinationId);

        if (source == null || destination == null) {
            System.out.println("Error: vertex missing for edge " + sourceId + " - " + destinationId);
            return;
        }

        source.addEdge(new Edge(source, destination, weight));
        destination.addEdge(new Edge(destination, source, weight));
    }

    public Collection<Vertex> getVertices() {
        return vertices.values();
    }

    public Vertex getVertex(String id) {
        return vertices.get(id);
    }

    public void loadVertices(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 2) {
                    addVertex(parts[0].trim(), parts[1].trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading vertices: " + e.getMessage());
        }
    }

    public void loadEdges(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 3) {
                    String source = parts[0].trim();
                    String destination = parts[1].trim();
                    int weight = Integer.parseInt(parts[2].trim());

                    addEdge(source, destination, weight);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading edges: " + e.getMessage());
        }
    }

    public void dijkstra(String startId) {
        Vertex start = vertices.get(startId);

        if (start == null) {
            System.out.println("Start vertex not found.");
            return;
        }

        Map<Vertex, Integer> distances = new HashMap<>();
        Map<Vertex, Vertex> previous = new HashMap<>();
        Set<Vertex> visited = new HashSet<>();

        for (Vertex vertex : vertices.values()) {
            distances.put(vertex, Integer.MAX_VALUE);
            previous.put(vertex, null);
        }

        distances.put(start, 0);

        PriorityQueue<Vertex> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex current = pq.poll();

            if (visited.contains(current)) {
                continue;
            }

            visited.add(current);

            for (Edge edge : current.getEdges()) {
                Vertex neighbor = edge.getDestination();

                if (!visited.contains(neighbor)) {
                    int newDistance = distances.get(current) + edge.getWeight();

                    if (newDistance < distances.get(neighbor)) {
                        distances.put(neighbor, newDistance);
                        previous.put(neighbor, current);
                        pq.add(neighbor);
                    }
                }
            }
        }

        System.out.println("\n--- Delivery Route Optimization: Dijkstra's Algorithm ---");
        System.out.println("Starting location: " + start);

        List<Vertex> sortedVertices = new ArrayList<>(vertices.values());
        sortedVertices.sort(Comparator.comparing(Vertex::getId));

        for (Vertex vertex : sortedVertices) {
            if (!vertex.equals(start)) {
                System.out.print("To " + vertex + ": ");
                printPath(vertex, previous);
                System.out.println(" | Total time: " + distances.get(vertex) + " minutes");
            }
        }
    }

    private void printPath(Vertex destination, Map<Vertex, Vertex> previous) {
        List<Vertex> path = new ArrayList<>();
        Vertex current = destination;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).getId());

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
    }

    public void prim(String startId) {
        Vertex start = vertices.get(startId);

        if (start == null) {
            System.out.println("Start vertex not found.");
            return;
        }

        Set<Vertex> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));
        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;

        visited.add(start);
        pq.addAll(start.getEdges());

        while (!pq.isEmpty() && visited.size() < vertices.size()) {
            Edge edge = pq.poll();
            Vertex next = edge.getDestination();

            if (visited.contains(next)) {
                continue;
            }

            visited.add(next);
            mst.add(edge);
            totalCost += edge.getWeight();

            for (Edge nextEdge : next.getEdges()) {
                if (!visited.contains(nextEdge.getDestination())) {
                    pq.add(nextEdge);
                }
            }
        }

        System.out.println("\n--- Infrastructure Cost Optimization: Prim's Algorithm ---");
        System.out.println("Starting location: " + start);
        System.out.println("Edges in the Minimum Spanning Tree:");

        for (Edge edge : mst) {
            System.out.println(edge.getSource().getId() + " - "
                    + edge.getDestination().getId()
                    + " | Cost: $" + edge.getWeight() + " million");
        }

        System.out.println("Total minimum cost: $" + totalCost + " million");
    }
}