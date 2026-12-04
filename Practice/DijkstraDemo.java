package Practice;

import java.util.*;

public class DijkstraDemo {

    // adj.get(u) holds {neighbour, weight}
    static void addEdge(List<List<int[]>> adj, int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
        adj.get(v).add(new int[]{u, w});     // remove for a directed graph
    }

    static void dijkstra(List<List<int[]>> adj, int src) {
        int n = adj.size();
        int[] dist = new int[n];
        int[] parent = new int[n];           // to rebuild the path
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        // min-heap ordered by distance: {vertex, distance}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int u = cur[0], d = cur[1];

            if (d > dist[u]) continue;       // stale entry, a better one was already processed

            for (int[] edge : adj.get(u)) {
                int v = edge[0], w = edge[1];
                if (dist[u] + w < dist[v]) { // relaxation
                    dist[v] = dist[u] + w;
                    parent[v] = u;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println(src + " -> " + i + " = " + dist[i] + "   path: " + path(parent, i));
        }
    }

    static String path(int[] parent, int v) {
        LinkedList<Integer> p = new LinkedList<>();
        for (int x = v; x != -1; x = parent[x]) p.addFirst(x);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < p.size(); i++) {
            if (i > 0) sb.append(" -> ");
            sb.append(p.get(i));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int n = 5;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        addEdge(adj, 0, 1, 4);
        addEdge(adj, 0, 2, 1);
        addEdge(adj, 1, 2, 2);
        addEdge(adj, 1, 3, 1);
        addEdge(adj, 2, 3, 5);
        addEdge(adj, 3, 4, 3);

        dijkstra(adj, 0);
    }
}