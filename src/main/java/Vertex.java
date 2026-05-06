// ANGIE PORTILLO RAM ID:02233442
// I certify that this submission is my own original work
import java.util.ArrayList;
import java.util.List;

public class Vertex {
    private String id;
    private String name;
    private List<Edge> edges;

    public Vertex(String id, String name) {
        this.id = id;
        this.name = name;
        this.edges = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void addEdge(Edge edge) {
        edges.add(edge);
    }

    @Override
    public String toString() {
        return id + " (" + name + ")";
    }
}