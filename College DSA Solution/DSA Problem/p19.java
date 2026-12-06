
import java.util.*;

public class p19 {

    // DFS Traversal Method
    static void DFS(ArrayList<Integer>[] graph,
                    int current,
                    boolean[] visited) {

        // Mark current vertex as visited
        visited[current] = true;

        // Print current vertex
        System.out.print(current + " ");

        // Visit all neighbours
        for (int neighbour : graph[current]) {

            // Check if neighbour is not visited
            if (!visited[neighbour]) {

                // Recursive DFS call
                DFS(graph, neighbour, visited);
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Take number of vertices
        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        // Step 2: Take number of edges
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        // Step 3: Create array of ArrayLists
        ArrayList<Integer>[] graph = new ArrayList[n];

        // Step 4: Initialize every ArrayList
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Step 5: Take edges from user
        System.out.println("Enter edges (u v):");

        for (int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            // Undirected graph
            graph[u].add(v);
            graph[v].add(u);
        }

        // Step 6: Take starting vertex
        System.out.print("Enter starting vertex: ");
        int start = sc.nextInt();

        // Step 7: Create visited array
        boolean[] visited = new boolean[n];

        // Step 8: Call DFS method
        System.out.print("DFS Traversal: ");
        DFS(graph, start, visited);

        sc.close();
    }
}
