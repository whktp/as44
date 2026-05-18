public class DepthFirstSearch<V> extends Search<V> {

    public DepthFirstSearch(UnweightedGraph<V> graph, V sourceData) {
        super(sourceData);
        if (sourceData != null) {
            dfs(graph, sourceData);
        }
    }

    private void dfs(UnweightedGraph<V> graph, V currentData) {
        marked.add(currentData);
        Vertex<V> v = graph.getVertex(currentData);
        if (v != null) {
            for (Vertex<V> w : v.getAdjacentVertices().keySet()) {
                V wData = w.getData();
                if (!marked.contains(wData)) {
                    edgeTo.put(wData, currentData);
                    dfs(graph, wData);
                }
            }
        }
    }
}