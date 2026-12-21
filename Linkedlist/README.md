# Package `Linkedlist`

Implementasi **Doubly Linked List** untuk tipe data `int`.

## Daftar File
- `Node.java` — merepresentasikan node dengan `data` (`int`), pointer `prev`, dan `next`.
- `Linkedlist.java` — mengelola `head`, `tail`, dan `size`.

## Method Utama

### `Node`
- `Node(int data)`
- `getData()` / `setData(int data)`
- `getPrev()` / `setPrev(Node prev)`
- `getNext()` / `setNext(Node next)`
- `hasPrev()` / `hasNext()`
- `unlink()` — memutus node dari `prev` dan `next`.

### `Linkedlist`
- `insert(int data)` — menambah elemen di akhir list.
- `insertAt(int index, int data)` — menyisipkan elemen pada indeks tertentu.
- `delete(int data)` — menghapus kemunculan pertama `data` (mengembalikan `boolean`).
- `bubbleSort()` / `bubbleSort(boolean ascending)` — mengurutkan elemen.
- `display()` — mencetak list dari `head` ke `tail`.
- `displayReverse()` — mencetak list dari `tail` ke `head`.
- `getSize()` — mengembalikan jumlah elemen.
- `getHead()` / `setHead(Node head)` & `getTail()` / `setTail(Node tail)` — akses pointer `head` dan `tail` (digunakan oleh package `Sorting`).

## Contoh Penggunaan
```java
import Linkedlist.Linkedlist;

Linkedlist list = new Linkedlist();
list.insert(30);
list.insert(10);
list.insertAt(1, 20);
list.bubbleSort();
list.display(); // 10 <-> 20 <-> 30
```

