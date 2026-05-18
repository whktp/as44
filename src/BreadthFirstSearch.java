import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(UnweightedGraph<V> graph, V sourceData) {
        super(sourceData);
        if (sourceData != null) {
            bfs(graph, sourceData);
        }
    }

    private void bfs(UnweightedGraph<V> graph, V sourceData) {
        Queue<V> queue = new LinkedList<>();
        marked.add(sourceData);
        queue.add(sourceData);

        while (!queue.isEmpty()) {
            V vData = queue.poll();
            Vertex<V> v = graph.getVertex(vData);
            if (v != null) {
                for (Vertex<V> w : v.getAdjacentVertices().keySet()) {
                    V wData = w.getData();
                    if (!marked.contains(wData)) {
                        edgeTo.put(wData, vData);
                        marked.add(wData);
                        queue.add(wData);
                    }
                }
            }
        }
    }
}