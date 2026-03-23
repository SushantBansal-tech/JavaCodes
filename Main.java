import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of graphs: ");
        int numGraphs = scanner.nextInt();
        ArrayList<Graph>[] graphArray = new ArrayList[numGraphs];

        for (int i = 0; i < numGraphs; i++) {
            System.out.print("Enter the number of vertices for graph " + (i + 1) + ": ");
            int numVertices = scanner.nextInt();
            graphArray[i] = new ArrayList<>();
            for (int j = 0; j < numVertices; j++) {
                System.out.print("Enter the edges for vertex " + (j + 1) + ": ");
                int numEdges = scanner.nextInt();
                Graph graph = new Graph(numEdges);
                for (int k = 0; k < numEdges; k++) {
                    int edge = scanner.nextInt();
                    graph.addEdge(edge);
                }
                graphArray[i].add(graph);
            }
        }

        // Print the array of ArrayList of Graph
        for (int i = 0; i < numGraphs; i++) {
            System.out.println("Graph " + (i + 1) + ":");
            for (Graph graph : graphArray[i]) {
                System.out.println(graph.getEdges());
            }
        }
    }
}

class Graph {
    private List<Integer> edges;

    public Graph(int numEdges) {
        this.edges = new ArrayList<>(numEdges);
    }

    public void addEdge(int edge) {
        this.edges.add(edge);
    }

    public List<Integer> getEdges() {
        return this.edges;
    }
}