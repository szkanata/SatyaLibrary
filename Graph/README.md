# Package `Graph`

Implementasi **Undirected Weighted Graph** menggunakan struktur `Node` (vertex) dan `Edge` (adjacency list), serta memanfaatkan `Queue.Queue` dan `Queue.Comparator` dari `SatyaLibrary` tanpa `java.util.*`.

## Daftar File
- `Node.java` — merepresentasikan vertex (`data` bertipe `int` dan daftar edge `headEdge`).
- `Edge.java` — merepresentasikan sisi (`from`, `to`, `weight`, `next`).
- `Graph.java` — mengelola kumpulan vertex (`Node[]`) dan algoritma graf.

## Method Utama (`Graph`)
- `addVertex(int data)` — menambahkan vertex baru (mengabaikan duplikat jika sudah ada).
- `findVertex(int data)` — mencari object `Node` berdasarkan nilai `data`.
- `addEdge(int fromData, int toData)` — menambahkan edge *undirected* dengan bobot default `1`.
- `addEdge(int fromData, int toData, int weight)` — menambahkan edge *undirected* dengan bobot tertentu.
- `setEdgeWeight(int fromData, int toData, int weight)` — mengubah nilai bobot pada edge yang sudah ada.
- `getTotalVertex()` — mengembalikan jumlah total vertex.
- `isConnected(int dataA, int dataB)` — mengecek apakah dua vertex terhubung menggunakan BFS (`Queue.Queue<Node>`).
- `removeVertex(int data)` — menghapus vertex beserta seluruh edge yang terhubung dengannya.
- `display()` — menampilkan adjacency list beserta bobot edge.
- `dijkstra(int startData)` / `dijkstra(int startData, int targetData)` — mencari jarak dan jalur terpendek (bobot non-negatif).
- `prim()` / `prim(int startData)` — mencari *Minimum Spanning Tree* (MST) dengan algoritma Prim.
- `kruskal()` — mencari *Minimum Spanning Tree* (MST) dengan algoritma Kruskal (mengurutkan edge via `Queue.Queue<Edge>` + `Queue.Comparator<Edge>` dan *Union-Find*).

## Contoh Penggunaan
```java
import Graph.Graph;

Graph g = new Graph();
g.addVertex(1);
g.addVertex(2);
g.addVertex(3);
g.addEdge(1, 2, 4);
g.addEdge(1, 3, 2);
g.addEdge(2, 3, 1);
g.dijkstra(1);
g.prim(1);
g.kruskal();
```

