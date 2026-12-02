package graph;

import java.util.ArrayList;
import java.util.List;

public class Digraph {
    private final List<List<Integer>> adjacency;

    public Digraph(int vertices) {
        adjacency = new ArrayList<>(vertices);
        for (int v = 0; v < vertices; v++) {
            adjacency.add(new ArrayList<>());
        }
    }

    public int V() {
        return adjacency.size();
    }

    public void addEdge(int v, int w) {
        if (v < 0 || v >= V() || w < 0 || w >= V()) {
            throw new IllegalArgumentException("Invalid vertex.");
        }
        adjacency.get(v).add(w);
    }

    public Iterable<Integer> adj(int v) {
        return adjacency.get(v);
    }
}
