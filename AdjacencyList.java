import java.util.ArrayList;
import java.util.Scanner;

public class AdjacencyList {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int vertices = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        System.out.print("Enter number of edges: ");
        int edges = sc.nextInt();

        System.out.println("Enter edges:");

        for (int i = 0; i < edges; i++) {

            System.out.print("Enter source vertex: ");
            int source = sc.nextInt();

            System.out.print("Enter destination vertex: ");
            int destination = sc.nextInt();

            graph.get(source).add(destination);
            graph.get(destination).add(source);
        }

        System.out.println("Adjacency List:");

        for (int i = 0; i < vertices; i++) {

            System.out.print(i + " -> ");

            for (int node : graph.get(i)) {
                System.out.print(node + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
