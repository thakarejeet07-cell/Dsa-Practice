// import java.util.*;

// public class PrimDemo {

//     static void addEdge(List<List<int[]>> adj, int u, int v, int w) {
//         adj.get(u).add(new int[]{v, w});
//         adj.get(v).add(new int[]{u, w});
//     }

//     static void prim(List<List<int[]>> adj, int start) {
//         int n = adj.size();
//         boolean[] inMST = new boolean[n];
//         int total = 0;

//         // heap entry: {vertex, weight of edge reaching it, parent}
//         PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
//         pq.add(new int[]{start, 0, -1});

//         System.out.println("Edges in MST:");
//         while (!pq.isEmpty()) {
//             int[] cur = pq.poll();
//             int u = cur[0], w = cur[1], par = cur[2];

//             if (inMST[u]) continue;          // already connected, skip
//             inMST[u] = true;
//             total += w;
//             if (par != -1) System.out.println(par + " - " + u + " (" + w + ")");

//             for (int[] e : adj.get(u)) {
//                 if (!inMST[e[0]]) {
//                     pq.add(new int[]{e[0], e[1], u});
//                 }
//             }
//         }
//         System.out.println("Total weight = " + total);
//     }

//     public static void main(String[] args) {
//         int n = 5;
//         List<List<int[]>> adj = new ArrayList<>();
//         for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

//         addEdge(adj, 0, 1, 4);
//         addEdge(adj, 0, 2, 1);
//         addEdge(adj, 1, 2, 2);
//         addEdge(adj, 1, 3, 1);
//         addEdge(adj, 2, 3, 5);
//         addEdge(adj, 3, 4, 3);

//         prim(adj, 0);
//     }
// }