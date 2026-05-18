import java.util.HashMap;
import java.util.Map;

public class UnweightedGraph<V> {
    protected Map<V, Vertex<V>> vertices;
    protected boolean undirected;

    public UnweightedGraph() {
        this(true);
    }

    public UnweightedGraph(boolean undirected) {
        this.undirected = undirected;
        this.vertices = new HashMap<>();
    }

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public void addEdge(V source, V dest) {
        addVertex(source);
        addVertex(dest);
        Vertex<V> vSource = vertices.get(source);
        Vertex<V> vDest = vertices.get(dest);

        vSource.addAdjacentVertex(vDest, 1D);
        if (undirected) {
            vDest.addAdjacentVertex(vSource, 1D);
        }
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public Iterable<Vertex<V>> getVertices() {
        return vertices.values();
    }
}