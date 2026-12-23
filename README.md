# algorithms

Personal practice repo for data structures and algorithms in Java.
The early exercises follow a data-structures book chapter by chapter (sorting in ch. 4–6,
stacks and queues in ch. 9, linked lists in ch. 14). The rest are grid, recursion and interview drills.

Every class has a `main` method, so you can run it from the IDE or from the command line:

```bash
javac -d out/production/algorithms-1 $(find src -name '*.java')
java -cp out/production/algorithms-1 sorting.BubbleSort
```

## Layout

| Package | Class | What it practices |
|---|---|---|
| `sorting` | `BubbleSort` | Swap adjacent pairs, early exit when sorted (O(N²)) |
| | `SelectionSort` | One swap per pass (O(N²), fewer swaps) |
| | `InsertionSort` | Shift and insert, fast on nearly sorted data |
| `datastructures.stack` | `Stack` | Array-backed LIFO stack that doubles when full |
| | `StackDemo` | Manual test of push/pop/peek and resizing |
| | `Linter` | Bracket matching with a stack (application of `Stack`) |
| `datastructures.queue` | `Queue` | Array-backed FIFO queue (dequeue shifts, O(N)) |
| | `QueueDemo` | Manual test of enqueue/dequeue and resizing |
| | `Queue2` | Circular queue, work in progress (modulo wrap-around warm-up) |
| `datastructures.linkedlist` | `LinkedList` | Singly linked list: add first/last, read, indexOf, insert at index |
| | `LinkedListDemo` | Manual test of `LinkedList` |
| `arrays` | `Reverse` | Rotate an array k steps with three reversals (LC 189) |
| `matrix` | `Matrix` | 2D traversals (rows, columns, diagonals, border, spiral), neighbors and directions, transpose, rotate, set zeroes |
| `recursion` | `Recursion` | Base and recursive cases, printing before or after the call, recursive sum, naive Fibonacci |
| `graphs` | `GridDfs` | Recursive DFS on grids: flood fill (LC 733), number of islands (LC 200), max area of island (LC 695) |
| | `MatrixBfs` | Level-by-level BFS on a grid with a queue |
| `interview` | `Diagnostic` | Longest consecutive sequence (LC 128), minimum size subarray sum (LC 209) |
| | `SmallestSum` | Minimize "A+B" by adding parentheses (similar to LC 2232) |

Exercises still in progress or with known issues are marked with a `NOTE` in their class
comment (`Linter`, `Queue2`, `SmallestSum`, `GridDfs.dfs`, `InsertionSort`).
