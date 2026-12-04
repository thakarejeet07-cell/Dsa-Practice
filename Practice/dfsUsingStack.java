package Practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class dfsUsingStack {
    public static void main(String[] args) {
        int V = 5; // Total cities: 0, 1, 2, 3, 4

        // Step 1: Create 5 empty boxes (one for each city)
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Connect the cities with two-way roads
        addEdge(adj, 0, 1);
        addEdge(adj, 0, 2);
        addEdge(adj, 1, 3);
        addEdge(adj, 1, 4);

        // Step 3: Start DFS from City 0
        System.out.print("DFS Order: ");
        dfs(0, V, adj);
    }

    static void addEdge(List<List<Integer>> adj, int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    static void dfs(int start, int V, List<List<Integer>> adj){
        boolean[] visited = new boolean[V];   // Checklist: true = already visited this city
        Stack<Integer> stack = new Stack<>(); // Stack of cities waiting to be explored

        // 1. Put the starting city into the stack
        stack.push(start);

        // 2. Keep going until there are no cities left in the stack
        while (!stack.isEmpty()) {
            // Take the top city out of the stack
            int current = stack.pop();
            visited[current] = true;
            for(int e : adj.get(current)){
                if(!visited[e]){
                    visited[e] = true;
                    stack.push(e);
                }
            }
        }

    }
}
