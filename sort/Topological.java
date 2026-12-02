package sort;

import graph.Digraph;
import java.util.ArrayDeque;
import java.util.Deque;

public class Topological {
    private final boolean[] marked;
    private final boolean[] onStack;
    private final Deque<Integer> reversePost = new ArrayDeque<>();

    public Topological(Digraph graph) {
        marked = new boolean[graph.V()];
        onStack = new boolean[graph.V()];

        for (int v = 0; v < graph.V(); v++) {
            if (!marked[v]) {
                dfs(graph, v);
            }
        }
    }

    private void dfs(Digraph graph, int v) {
        marked[v] = true;
        onStack[v] = true;

        for (int w : graph.adj(v)) {
            if (onStack[w]) {
                throw new IllegalArgumentException("Prerequisites contain a cycle.");
            }
            if (!marked[w]) {
                dfs(graph, w);
            }
        }

        onStack[v] = false;
        reversePost.push(v);
    }

    public Iterable<Integer> order() {
        return reversePost;
    }
}
