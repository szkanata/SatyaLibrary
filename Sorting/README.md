# Package `Sorting`

Kumpulan algoritma pengurutan yang beroperasi langsung pada `Linkedlist.Linkedlist` dan `Linkedlist.Node` dari `SatyaLibrary`.

## Daftar File
- `BubbleSort.java` — `BubbleSort.sort(Linkedlist list)`
- `InsertionSort.java` — `InsertionSort.sort(Linkedlist list)` (menjaga pointer `next`, `prev`, dan `tail`)
- `MergeSort.java` — `MergeSort.sort(Linkedlist list)` (menjaga pointer `next`, `prev`, dan `tail`)
- `QuickSort.java` — `QuickSort.sort(Linkedlist list)`
- `SelectionSort.java` — `SelectionSort.sort(Linkedlist list)`
- `ShellSort.java` — `ShellSort.sort(Linkedlist list)`
- `Main.java` — contoh sederhana menjalankan `BubbleSort.sort(list)`

## Contoh Penggunaan
```java
import Linkedlist.Linkedlist;
import Sorting.MergeSort;

Linkedlist list = new Linkedlist();
list.insert(40);
list.insert(10);
list.insert(20);
MergeSort.sort(list);
list.display(); // 10 <-> 20 <-> 40
```

