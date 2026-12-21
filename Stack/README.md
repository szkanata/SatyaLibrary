# Package `Stack`

Implementasi **Generic Stack** (`LIFO`) untuk tipe data yang mengimplementasikan `Comparable<T>`.

## Daftar File
- `Stack.java` — `Stack<T extends Comparable<T>>` berbasis linked node internal (`private static class Node<T>`).

## Method Utama
- `push(T value)` — menambahkan elemen ke posisi paling atas (`top`).
- `pop()` — mengambil dan menghapus elemen teratas (melempar `IllegalStateException` jika kosong).
- `peek()` — melihat nilai elemen teratas tanpa menghapus.
- `display()` — mencetak seluruh isi stack dari `top` ke bawah.
- `displayTop()` — mencetak elemen `top`.
- `isEmpty()` / `size()` — mengecek status kosong dan jumlah elemen.
- `insertionSort()` / `insertionSort(boolean ascending)` — mengurutkan elemen stack secara *ascending* atau *descending*.

## Contoh Penggunaan
```java
import Stack.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(30);
stack.push(10);
stack.push(20);
stack.insertionSort();
stack.display(); // [top -> 10 -> 20 -> 30]
```

