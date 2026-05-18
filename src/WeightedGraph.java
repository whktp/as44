public class WeightedGraph<V> extends UnweightedGraph<V> {

    public WeightedGraph() {
        super(true);
    }

    public WeightedGraph(boolean undirected) {
        super(undirected);
    }

    public void addEdge(V source, V dest, double weight) {
        addVertex(source);
        addVertex(dest);
        Vertex<V> vSource = vertices.get(source);
        Vertex<V> vDest = vertices.get(dest);

        vSource.addAdjacentVertex(vDest, weight);
        if (undirected) {
            vDest.addAdjacentVertex(vSource, weight);
        }
    }
}