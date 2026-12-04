package Practice;
import java.util.*;

public class bfs {

        static void addEdge(List<List<Integer>> adj, int u, int v){
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        static void bfs(List<List<Integer>> adj, int src){
            int n = adj.size();
            Queue<Integer> q = new LinkedList<>();
            boolean [] visited = new boolean [n];

            q.add(src);
            visited[src] = true;
            while(!q.isEmpty()){
                int curr = q.poll();

                for(int ele : adj.get(curr)){
                    if(!visited[ele]){
                        q.add(ele);
                        visited[ele] = true;
                    }
                }
            }
        }

        public static void main(String[] args) {
        int n = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        addEdge(adj, 0, 1);
        addEdge(adj, 0, 2);
        addEdge(adj, 1, 3);
        addEdge(adj, 1, 4);
        addEdge(adj, 2, 4);
        addEdge(adj, 3, 5);
        addEdge(adj, 4, 5);

        bfs(adj, 0);
    }  
}
