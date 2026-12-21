# Package `Queue`

Implementasi **Generic Queue** (`FIFO`) beserta `Comparator` kustom dan exception khusus.

## Daftar File
- `Queue.java` — `Queue<T>` dengan internal `private static class Node<T>`.
- `Comparator.java` — `interface Comparator<T>` dengan method `int compare(T a, T b)` sebagai alternatif `java.util.Comparator`.
- `EmptyQueueException.java` — `RuntimeException` saat `dequeue()`, `getFront()`, atau `getRear()` dipanggil pada queue kosong.
- `Node.java` — class `Node` (`int`) terpisah.

## Method Utama (`Queue<T>`)
- `enqueue(T data)` — menambahkan elemen ke bagian belakang (`last`).
- `dequeue()` — mengambil dan menghapus elemen terdepan (`first`).
- `getFront()` / `getRear()` — melihat elemen terdepan / paling belakang tanpa menghapus.
- `isEmpty()` / `getSize()` — mengecek status kosong dan jumlah elemen.
- `selectionSort()` / `selectionSort(boolean ascending)` — mengurutkan elemen yang mengimplementasikan `Comparable`.
- `selectionSort(Comparator<? super T> comparator)` / `selectionSort(Comparator<? super T> comparator, boolean ascending)` — mengurutkan elemen menggunakan `Queue.Comparator` kustom.

## Contoh Penggunaan
```java
import Queue.Queue;

Queue<Integer> q = new Queue<>();
q.enqueue(30);
q.enqueue(10);
q.enqueue(20);
q.selectionSort();
System.out.println(q.dequeue()); // 10
```

