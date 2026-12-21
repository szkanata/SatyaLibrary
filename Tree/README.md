# Package `Tree`

Implementasi **Binary Tree** (`Node` dan `Tree`) menggunakan **BFS** (memakai `Queue.Queue<Node>` dari `SatyaLibrary`) untuk operasi penyisipan dan penghapusan.

## Daftar File
- `Node.java` — menyimpan `data` (`int`), `left` (`Node`), dan `right` (`Node`), beserta getter/setter dan `hasLeft()` / `hasRight()`.
- `Tree.java` — mengelola `root` dengan operasi BFS dan DFS.

## Method Utama (`Tree`)
- `insert(int data)` — menyisipkan node baru secara level-order menggunakan BFS.
- `delete(int data)` — mencari node target dengan BFS, mengganti nilainya dengan node terdalam paling kanan, lalu menghapus node terdalam tersebut.
- `displayPreorder()` — traversal Preorder (`Root -> Left -> Right`).
- `displayInorder()` — traversal Inorder (`Left -> Root -> Right`).
- `displayPostorder()` — traversal Postorder (`Left -> Right -> Root`).
- `displayLevelOrder()` — traversal Level Order menggunakan BFS (`Queue.Queue<Node>`).
- `getHeight()` — menghitung tinggi tree dalam jumlah level (`0` jika kosong, `1` jika hanya `root`).
- `isEmpty()` / `getRoot()` — mengecek status kosong dan mengambil `root`.

## Contoh Penggunaan
```java
import Tree.Tree;

Tree tree = new Tree();
tree.insert(1);
tree.insert(2);
tree.insert(3);
tree.displayLevelOrder(); // 1 2 3
System.out.println("Height: " + tree.getHeight()); // 2
```

