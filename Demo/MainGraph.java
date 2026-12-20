package Demo;

import Graph.Graph;

public class MainGraph {
    public static void main(String[] args) {
        Graph graph = new Graph();

        for (int i = 1; i <= 6; i++) {
            graph.addVertex(i);
        }

        graph.addEdge(1, 2, 4);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 1);
        graph.addEdge(2, 4, 5);
        graph.addEdge(3, 4, 8);
        graph.addEdge(3, 5, 10);
        graph.addEdge(4, 5, 2);
        graph.setEdgeWeight(3, 5, 3);

        System.out.println("Total vertex: " + graph.getTotalVertex());
        graph.display();

        System.out.println("Apakah 1 & 5 terhubung? " + graph.isConnected(1, 5));
        System.out.println("Apakah 1 & 6 terhubung? " + graph.isConnected(1, 6));

        System.out.println("Hapus vertex 6: " + graph.removeVertex(6));
        System.out.println("Total vertex setelah hapus 6: " + graph.getTotalVertex());

        graph.dijkstra(1);
        graph.prim(1);
        graph.kruskal();
    }
}
