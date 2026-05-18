import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private Map<V, Double> distTo;
    private PriorityQueue<V> pq;

    public DijkstraSearch(WeightedGraph<V> graph, V sourceData) {
        super(sourceData);
        if (sourceData == null) return;

        distTo = new HashMap<>();
        pq = new PriorityQueue<>(Comparator.comparingDouble(v -> distTo.getOrDefault(v, Double.POSITIVE_INFINITY)));

        for (Vertex<V> v : graph.getVertices()) {
            distTo.put(v.getData(), Double.POSITIVE_INFINITY);
        }
        distTo.put(sourceData, 0.0);

        pq.add(sourceData);

        while (!pq.isEmpty()) {
            V vData = pq.poll();
            Vertex<V> v = graph.getVertex(vData);
            if (v != null) {
                for (Map.Entry<Vertex<V>, Double> entry : v.getAdjacentVertices().entrySet()) {
                    relax(vData, entry.getKey().getData(), entry.getValue());
                }
            }
        }
    }

    private void relax(V v, V w, double weight) {
        if (distTo.get(w) > distTo.get(v) + weight) {
            distTo.put(w, distTo.get(v) + weight);
            edgeTo.put(w, v);
            marked.add(w);

            pq.remove(w);
            pq.add(w);
        }
    }
}