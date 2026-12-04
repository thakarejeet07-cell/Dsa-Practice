package graph;

import java.util.*;

public class EulerCycleEasy {

    // =========================================================================
    // HELPER CLASS: Represents a single two-way road with a unique sticker ID
    // =========================================================================
    static class Edge {
        int to; // Which city this road leads to
        int id; // A unique sticker number on the road (0, 1, 2, 3, 4, 5)

        Edge(int to, int id) {
            this.to = to;
            this.id = id;
        }
    }

    // =========================================================================
    // 1. MAIN FUNCTION: Sets up the cities/roads and runs the 3 main steps
    // =========================================================================
    public static void main(String[] args) {
        int V = 5;           // Total number of cities (0, 1, 2, 3, 4)
        int startVertex = 0; // Our truck starts at City 0

        // All 6 two-way roads given in the question
        int[][] edges = {
            {0, 1}, {1, 2}, {2, 0},
            {0, 3}, {3, 4}, {4, 0}
        };

        // Step A: Create 5 empty boxes (one box for each city to hold its road notes)
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Step B: Put road notes inside the boxes
        // Since roads work both ways, we add a note in BOTH cities' boxes
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0]; // First city
            int v = edges[i][1]; // Second city

            adj.get(u).add(new Edge(v, i)); // Note in Box u: "Road #i goes to City v"
            adj.get(v).add(new Edge(u, i)); // Note in Box v: "Road #i goes to City u"
        }

        // Step 1: Ask the Security Guard if an Euler Cycle is even possible
        if (!hasEulerCycle(V, adj, startVertex)) {
            System.out.println("No Euler Cycle exists in this graph.");
            return; // Stop the program early if impossible
        }
        System.out.println("Euler Cycle exists!");

        // Step 2: Run Hierholzer's Algorithm to find the exact route
        List<Integer> cycle = findEulerCycle(V, edges.length, adj, startVertex);

        // Step 3: Print the route nicely with arrows (0 -> 1 -> 2 -> ...)
        System.out.print("Euler Cycle: ");
        for (int i = 0; i < cycle.size(); i++) {
            System.out.print(cycle.get(i));
            if (i < cycle.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();

        // Step 4: Ask the Final Inspector to double-check our answer
        verifyEulerCycle(cycle, edges, startVertex);
    }

    // =========================================================================
    // 2. SECURITY GUARD: Checks if an Euler Cycle can exist before driving
    // =========================================================================
    static boolean hasEulerCycle(int V, List<List<Edge>> adj, int start) {
        // Rule 1: Every city MUST have an even number of roads (2, 4, 6...)
        // (1 road to enter the city + 1 road to leave the city)
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                return false; // Found a city with odd roads -> impossible!
            }
        }

        // Rule 2: All cities with roads must be connected (no separate islands)
        // We use a simple BFS search starting from City 0 to see which cities we can reach
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int currentCity = queue.poll();

            // Check every road connected to currentCity
            for (Edge road : adj.get(currentCity)) {
                if (!visited[road.to]) {
                    visited[road.to] = true; // Mark neighbor city as reachable
                    queue.add(road.to);
                }
            }
        }

        // Make sure no city with roads was left unvisited (isolated)
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return false; // Found a disconnected city -> impossible!
            }
        }

        return true; // Passed both rules!
    }

    // =========================================================================
    // 3. THE DRIVER (Hierholzer's Algorithm): Finds the Euler Cycle route
    // =========================================================================
    static List<Integer> findEulerCycle(int V, int E, List<List<Edge>> adj, int start) {
        boolean[] usedEdge = new boolean[E]; // Tracks which road stickers are already USED
        int[] ptr = new int[V];              // Remembers which road note to check next in each city's box
        Stack<Integer> currentPath = new Stack<>(); // Keeps track of the path our truck is driving
        List<Integer> circuit = new ArrayList<>();  // Stores the final route (in reverse order first)

        // Start our truck at City 0
        currentPath.push(start);

        // Keep going until our stack of cities is completely empty
        while (!currentPath.isEmpty()) {
            int u = currentPath.peek(); // Look at the city our truck is currently in

            // Skip past any road notes in Box u that have already been USED
            while (ptr[u] < adj.get(u).size() && usedEdge[adj.get(u).get(ptr[u]).id]) {
                ptr[u]++;
            }

            // If City u still has an unused road available:
            if (ptr[u] < adj.get(u).size()) {
                Edge nextRoad = adj.get(u).get(ptr[u]++); // Pick that unused road
                usedEdge[nextRoad.id] = true;             // Put a "USED" checkmark on its sticker
                currentPath.push(nextRoad.to);            // Drive to the next city
            } 
            // If City u has NO unused roads left:
            else {
                // We finished all roads from this city!
                // Save this city to our final list and step backward to the previous city
                circuit.add(currentPath.pop());
            }
        }

        // Because cities were added as we stepped backward, reverse the list to get the forward route
        Collections.reverse(circuit);
        return circuit;
    }

    // =========================================================================
    // 4. FINAL INSPECTOR: Proves that our found route meets every requirement
    // =========================================================================
    static void verifyEulerCycle(List<Integer> cycle, int[][] edges, int start) {
        // Check 1: Did we start at City 0 AND end back at City 0?
        boolean startsAndEndsAtOrigin = (cycle.get(0) == start) &&
                                        (cycle.get(cycle.size() - 1) == start);

        // Check 2: Did we drive over all 6 roads? (Visiting 7 cities means 6 roads driven)
        boolean exactEdgeCount = (cycle.size() - 1 == edges.length);

        System.out.println("\n--- Verification ---");
        System.out.println("Starts and ends at vertex " + start + ": " + startsAndEndsAtOrigin);
        System.out.println("Total edges traversed: " + (cycle.size() - 1) + " / " + edges.length);
        System.out.println("Valid Euler Cycle: " + (startsAndEndsAtOrigin && exactEdgeCount));
    }
}