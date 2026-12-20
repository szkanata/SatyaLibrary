package Graph;

import Queue.Comparator;
import Queue.Queue;

public class Graph {
    private static final int INF = Integer.MAX_VALUE;

    private Node[] vertices;
    private int totalVertex;

    public Graph() {
        this.vertices = new Node[10];
        this.totalVertex = 0;
    }

    private void ensureCapacity() {
        if (totalVertex < vertices.length) {
            return;
        }
        Node[] expanded = new Node[vertices.length * 2];
        for (int i = 0; i < totalVertex; i++) {
            expanded[i] = vertices[i];
        }
        vertices = expanded;
    }

    private int indexOf(int data) {
        for (int i = 0; i < totalVertex; i++) {
            if (vertices[i].getData() == data) {
                return i;
            }
        }
        return -1;
    }

    private int indexOf(Node node) {
        for (int i = 0; i < totalVertex; i++) {
            if (vertices[i] == node) {
                return i;
            }
        }
        return -1;
    }

    public Node findVertex(int data) {
        int idx = indexOf(data);
        if (idx == -1) {
            return null;
        } else {
            return vertices[idx];
        }
    }

    public Node addVertex(int data) {
        Node existing = findVertex(data);
        if (existing != null) {
            return existing;
        }

        ensureCapacity();
        Node newNode = new Node(data);
        vertices[totalVertex++] = newNode;
        return newNode;
    }

    public void addEdge(int fromData, int toData) {
        addEdge(fromData, toData, 1);
    }

    public void addEdge(int fromData, int toData, int weight) {
        Node from = findVertex(fromData);
        Node to = findVertex(toData);

        if (from == null || to == null) {
            throw new IllegalArgumentException("Kedua vertex harus sudah ditambahkan terlebih dahulu.");
        }

        from.addEdge(to, weight);
        if (from != to) {
            to.addEdge(from, weight);
        }
    }

    public boolean setEdgeWeight(int fromData, int toData, int weight) {
        Node from = findVertex(fromData);
        Node to = findVertex(toData);
        if (from == null || to == null) {
            return false;
        }

        Edge forward = from.findEdge(to);
        if (forward == null) {
            return false;
        }

        forward.setWeight(weight);
        if (from != to) {
            Edge backward = to.findEdge(from);
            if (backward != null) {
                backward.setWeight(weight);
            }
        }
        return true;
    }

    public int getTotalVertex() {
        return totalVertex;
    }

    public boolean isConnected(int dataA, int dataB) {
        int startIdx = indexOf(dataA);
        int targetIdx = indexOf(dataB);
        if (startIdx == -1 || targetIdx == -1) {
            return false;
        }
        if (startIdx == targetIdx) {
            return true;
        }

        boolean[] visited = new boolean[totalVertex];
        Queue<Node> queue = new Queue<>();

        visited[startIdx] = true;
        queue.enqueue(vertices[startIdx]);

        while (!queue.isEmpty()) {
            Node current = queue.dequeue();
            Edge edge = current.getHeadEdge();

            while (edge != null) {
                Node neighbor = edge.getTo();
                int neighborIdx = indexOf(neighbor);
                if (neighborIdx == targetIdx) {
                    return true;
                }
                if (neighborIdx != -1 && !visited[neighborIdx]) {
                    visited[neighborIdx] = true;
                    queue.enqueue(neighbor);
                }
                edge = edge.getNext();
            }
        }
        return false;
    }

    public boolean removeVertex(int data) {
        int idx = indexOf(data);
        if (idx == -1) {
            return false;
        }

        Node target = vertices[idx];

        for (int i = 0; i < totalVertex; i++) {
            if (i != idx) {
                vertices[i].removeEdgeTo(target);
            }
        }

        for (int i = idx; i < totalVertex - 1; i++) {
            vertices[i] = vertices[i + 1];
        }
        vertices[--totalVertex] = null;
        return true;
    }

    public void display() {
        if (totalVertex == 0) {
            System.out.println("Graph kosong");
            return;
        }

        for (int i = 0; i < totalVertex; i++) {
            Node v = vertices[i];
            System.out.print(v.getData() + " -> ");
            Edge e = v.getHeadEdge();
            if (e == null) {
                System.out.print("(tidak ada edge)");
            }
            while (e != null) {
                System.out.print(e.getTo().getData() + "(" + e.getWeight() + ")");
                if (e.getNext() != null) {
                    System.out.print(", ");
                }
                e = e.getNext();
            }
            System.out.println();
        }
    }

    public void dijkstra(int startData) {
        int startIdx = indexOf(startData);
        if (startIdx == -1) {
            System.out.println("Vertex awal tidak ditemukan: " + startData);
            return;
        }

        int[] dist = new int[totalVertex];
        int[] parent = new int[totalVertex];
        boolean[] visited = new boolean[totalVertex];

        runDijkstra(startIdx, dist, parent, visited);

        System.out.println("Dijkstra dari vertex " + startData + ":");
        for (int i = 0; i < totalVertex; i++) {
            System.out.print("Ke " + vertices[i].getData() + ": ");
            if (dist[i] == INF) {
                System.out.println("Tidak terhubung");
            } else {
                System.out.print("jarak = " + dist[i] + ", jalur = ");
                printPath(parent, i);
                System.out.println();
            }
        }
    }

    public int dijkstra(int startData, int targetData) {
        int startIdx = indexOf(startData);
        int targetIdx = indexOf(targetData);
        if (startIdx == -1 || targetIdx == -1) {
            return -1;
        }

        int[] dist = new int[totalVertex];
        int[] parent = new int[totalVertex];
        boolean[] visited = new boolean[totalVertex];

        runDijkstra(startIdx, dist, parent, visited);

        return dist[targetIdx] == INF ? -1 : dist[targetIdx];
    }

    private void runDijkstra(int startIdx, int[] dist, int[] parent, boolean[] visited) {
        for (int i = 0; i < totalVertex; i++) {
            dist[i] = INF;
            parent[i] = -1;
            visited[i] = false;
        }
        dist[startIdx] = 0;

        for (int step = 0; step < totalVertex; step++) {
            int u = -1;
            int minDist = INF;
            for (int i = 0; i < totalVertex; i++) {
                if (!visited[i] && dist[i] < minDist) {
                    minDist = dist[i];
                    u = i;
                }
            }

            if (u == -1) {
                break;
            }
            visited[u] = true;

            Edge edge = vertices[u].getHeadEdge();
            while (edge != null) {
                if (edge.getWeight() < 0) {
                    throw new IllegalStateException("Dijkstra tidak mendukung bobot edge negatif.");
                }
                int v = indexOf(edge.getTo());
                if (v != -1 && !visited[v] && dist[u] != INF) {
                    int newDist = dist[u] + edge.getWeight();
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        parent[v] = u;
                    }
                }
                edge = edge.getNext();
            }
        }
    }

    private void printPath(int[] parent, int idx) {
        if (idx == -1) {
            return;
        }
        if (parent[idx] != -1) {
            printPath(parent, parent[idx]);
            System.out.print(" -> ");
        }
        System.out.print(vertices[idx].getData());
    }

    public void prim() {
        if (totalVertex == 0) {
            System.out.println("Graph kosong");
            return;
        }
        prim(vertices[0].getData());
    }

    public void prim(int startData) {
        int startIdx = indexOf(startData);
        if (startIdx == -1) {
            System.out.println("Vertex awal tidak ditemukan: " + startData);
            return;
        }

        int[] key = new int[totalVertex];
        int[] parent = new int[totalVertex];
        boolean[] inMST = new boolean[totalVertex];

        for (int i = 0; i < totalVertex; i++) {
            key[i] = INF;
            parent[i] = -1;
            inMST[i] = false;
        }
        key[startIdx] = 0;

        for (int step = 0; step < totalVertex; step++) {
            int u = -1;
            int minKey = INF;
            for (int i = 0; i < totalVertex; i++) {
                if (!inMST[i] && key[i] < minKey) {
                    minKey = key[i];
                    u = i;
                }
            }

            if (u == -1) {
                break;
            }
            inMST[u] = true;

            Edge edge = vertices[u].getHeadEdge();
            while (edge != null) {
                int v = indexOf(edge.getTo());
                if (v != -1 && !inMST[v] && edge.getWeight() < key[v]) {
                    key[v] = edge.getWeight();
                    parent[v] = u;
                }
                edge = edge.getNext();
            }
        }

        int totalWeight = 0;
        int edgeCount = 0;
        System.out.println("Prim MST (mulai dari " + startData + "):");
        for (int i = 0; i < totalVertex; i++) {
            if (parent[i] != -1) {
                System.out.println(vertices[parent[i]].getData() + " - " + vertices[i].getData() + " (bobot: " + key[i] + ")");
                totalWeight += key[i];
                edgeCount++;
            }
        }
        if (edgeCount < totalVertex - 1) {
            System.out.println("Catatan: Graph tidak terhubung penuh (hanya komponen yang terjangkau).");
        }
        System.out.println("Total bobot MST: " + totalWeight);
    }

    public void kruskal() {
        if (totalVertex == 0) {
            System.out.println("Graph kosong");
            return;
        }

        Queue<Edge> edgeQueue = new Queue<>();
        for (int i = 0; i < totalVertex; i++) {
            Edge e = vertices[i].getHeadEdge();
            while (e != null) {
                int j = indexOf(e.getTo());
                if (i < j) {
                    edgeQueue.enqueue(e);
                }
                e = e.getNext();
            }
        }

        edgeQueue.selectionSort(new Comparator<Edge>() {
            @Override
            public int compare(Edge a, Edge b) {
                return Integer.compare(a.getWeight(), b.getWeight());
            }
        });

        int[] parent = new int[totalVertex];
        int[] rank = new int[totalVertex];
        for (int i = 0; i < totalVertex; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        int totalWeight = 0;
        int edgeCount = 0;
        System.out.println("Kruskal MST:");
        while (!edgeQueue.isEmpty() && edgeCount < totalVertex - 1) {
            Edge edge = edgeQueue.dequeue();
            int u = indexOf(edge.getFrom());
            int v = indexOf(edge.getTo());

            int rootU = findRoot(parent, u);
            int rootV = findRoot(parent, v);

            if (rootU != rootV) {
                System.out.println(edge.getFrom().getData() + " - " + edge.getTo().getData() + " (bobot: " + edge.getWeight() + ")");
                totalWeight += edge.getWeight();
                edgeCount++;
                union(parent, rank, rootU, rootV);
            }
        }

        if (edgeCount < totalVertex - 1) {
            System.out.println("Catatan: Graph tidak terhubung penuh.");
        }
        System.out.println("Total bobot MST: " + totalWeight);
    }

    private int findRoot(int[] parent, int i) {
        if (parent[i] != i) {
            parent[i] = findRoot(parent, parent[i]);
        }
        return parent[i];
    }

    private void union(int[] parent, int[] rank, int x, int y) {
        if (rank[x] < rank[y]) {
            parent[x] = y;
        } else if (rank[x] > rank[y]) {
            parent[y] = x;
        } else {
            parent[y] = x;
            rank[x]++;
        }
    }
}
