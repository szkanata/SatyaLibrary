# SatyaLibrary

Kumpulan struktur data dan algoritma dalam bahasa Java yang dikemas per package (tanpa ketergantungan pada `java.util.*`), serta tersedia dalam bentuk arsip `SatyaLibrary.jar` agar mudah digunakan dari folder atau project mana saja.

## Struktur Folder & Package

| Package / Folder | Deskripsi | Dokumentasi |
| :--- | :--- | :--- |
| `Linkedlist` | Doubly Linked List (`int`) lengkap dengan insert, delete, traversal dua arah, dan `bubbleSort` | [Linkedlist/README.md](./Linkedlist/README.md) |
| `Queue` | Generic Queue (`Queue<T>`) dengan `Comparator<T>`, `EmptyQueueException`, dan `selectionSort` | [Queue/README.md](./Queue/README.md) |
| `Stack` | Generic Stack (`Stack<T extends Comparable<T>>`) dengan `insertionSort` | [Stack/README.md](./Stack/README.md) |
| `Tree` | Binary Tree (`Node` + `Tree`) menggunakan BFS untuk `insert` & `delete`, traversal DFS/BFS, dan `getHeight` | [Tree/README.md](./Tree/README.md) |
| `Graph` | Undirected Weighted Graph (`Node`, `Edge`, `Graph`) dengan konektivitas BFS, Dijkstra, Prim, dan Kruskal | [Graph/README.md](./Graph/README.md) |
| `Sorting` | 6 algoritma sorting (`BubbleSort`, `InsertionSort`, `MergeSort`, `QuickSort`, `SelectionSort`, `ShellSort`) untuk `Linkedlist` | [Sorting/README.md](./Sorting/README.md) |
| `Demo` | Program `main` contoh penggunaan masing-masing package (`MainList`, `MainQueue`, `MainStack`, `MainTree`, `MainGraph`) | [Demo/README.md](./Demo/README.md) |

## Cara Menggunakan di Folder Lain

### 1. Menggunakan `SatyaLibrary.jar`
```powershell
javac -cp ".;C:\Users\LENOVO\SatyaLibrary\SatyaLibrary.jar" Main.java
java -cp ".;C:\Users\LENOVO\SatyaLibrary\SatyaLibrary.jar" Main
```

### 2. Menggunakan Source Folder Langsung
```powershell
javac -cp ".;C:\Users\LENOVO\SatyaLibrary" Main.java
java -cp ".;C:\Users\LENOVO\SatyaLibrary" Main
```

### 3. Menjalankan Demo Langsung dari `.jar`
```powershell
java -cp "C:\Users\LENOVO\SatyaLibrary\SatyaLibrary.jar" Demo.MainList
java -cp "C:\Users\LENOVO\SatyaLibrary\SatyaLibrary.jar" Demo.MainQueue
java -cp "C:\Users\LENOVO\SatyaLibrary\SatyaLibrary.jar" Demo.MainStack
java -cp "C:\Users\LENOVO\SatyaLibrary\SatyaLibrary.jar" Demo.MainTree
java -cp "C:\Users\LENOVO\SatyaLibrary\SatyaLibrary.jar" Demo.MainGraph
```

### 4. Konfigurasi VS Code
Tambahkan ke `.vscode/settings.json` pada project Anda:
```json
{
    "java.project.referencedLibraries": [
        "C:\\Users\\LENOVO\\SatyaLibrary\\SatyaLibrary.jar"
    ]
}
```
