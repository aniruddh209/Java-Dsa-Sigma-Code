
import java.util.*;

public class p20 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Take number of vertices
        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        // Step 2: Create arrays
        int[] indegree = new int[n];
        int[] outdegree = new int[n];

        // Step 3: Take edges until user enters -1
        System.out.println("Enter edges (u v). Enter -1 to stop:");

        while (true) {

            System.out.print("Enter source vertex: ");
            int u = sc.nextInt();

            // Stop if user enters -1
            if (u == -1) {
                break;
            }

            System.out.print("Enter destination vertex: ");
            int v = sc.nextInt();

            // Check whether vertices are valid
            if (u < 0 || u >= n || v < 0 || v >= n) {
                System.out.println("Invalid vertex! Try again.");
                continue;
            }

            // Increase outdegree of source
            outdegree[u]++;

            // Increase indegree of destination
            indegree[v]++;
        }

        // Step 4: Display degree of every vertex
        System.out.println("\nVertex\tIndegree\tOutdegree\tTotal Degree");

        for (int i = 0; i < n; i++) {

            int totalDegree = indegree[i] + outdegree[i];

            System.out.println(
                i + "\t" +
                indegree[i] + "\t\t" +
                outdegree[i] + "\t\t" +
                totalDegree
            );
        }

        sc.close();
    }
}
