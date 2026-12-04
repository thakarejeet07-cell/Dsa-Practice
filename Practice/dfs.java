// package Practice;
// import java.util.*;

// public class dfs {

//     static void addEdge(List<List<Integer>> adj, int u, int v){
//         adj.get(u).add(v);
//         adj.get(v).add(u);
//     }
//     static void dfs(List<List<Integer>> adj, int src, boolean [] visted){
//         visted[src] = true;
//         for(int e : adj.get(u)){
//             if(!visted[e]){
//                 dfs(adj,src+1,visted);
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int n = 6;
//         List<List<Integer>> adj = new ArrayList<>();
//         for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

//         addEdge(adj, 0, 1);
//         addEdge(adj, 0, 2);
//         addEdge(adj, 1, 3);
//         addEdge(adj, 1, 4);
//         addEdge(adj, 2, 4);
//         addEdge(adj, 3, 5);
//         addEdge(adj, 4, 5);

//         System.out.print("Recursive DFS: ");
//         dfs(adj, 0, new boolean[n]);
//     }   
// }
