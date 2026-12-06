
import java.util.*;

public class p18 {

    // BFS Traversal Method
    static void BFS(ArrayList<Integer>[] graph, int start, int n) {

        // Create visited array
        boolean[] visited = new boolean[n];

        // Create Queue
        Queue<Integer> queue = new LinkedList<>();

        // Mark starting vertex as visited
        visited[start] = true;

        // Add starting vertex to Queue
        queue.add(start);

        System.out.print("BFS Traversal: ");

        // Continue until Queue becomes empty
        while (!queue.isEmpty()) {

            // Remove first element from Queue
            int current = queue.remove();

            // Print current vertex
            System.out.print(current + " ");

            // Visit all neighbours
            for (int neighbour : graph[current]) {

                // Check if neighbour is not visited
                if (!visited[neighbour]) {

                    // Mark neighbour as visited
                    visited[neighbour] = true;

                    // Add neighbour to Queue
                    queue.add(neighbour);
                }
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

        // Step 7: Call BFS method
        BFS(graph, start, n);

        sc.close();
    }
}
