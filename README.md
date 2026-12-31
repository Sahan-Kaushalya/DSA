# Data Structures and Algorithms in Java

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Java-17+-007396?style=for-the-badge&logo=java&logoColor=white" alt="Java 17">
  <img src="https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/github/stars/Sahan-Kaushalya/DSA?style=for-the-badge" alt="GitHub stars">
  <img src="https://img.shields.io/github/issues/Sahan-Kaushalya/DSA?style=for-the-badge" alt="GitHub issues">
</p>

A Java 17 collection of fundamental data structures and algorithms, implemented with practical examples and runnable demonstration classes.

## Table of Contents

- [Included Data Structures](#included-data-structures)
- [Theory](#theory)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Building the Project](#building-the-project)
- [Running Examples](#running-examples)
- [Usage Examples](#usage-examples)
- [Contributing](#contributing)
- [Author](#author)

## Included Data Structures

### Arrays

| Implementation | Package | Highlights |
|---|---|---|
| [`Array`](src/main/java/lk/kaushalya/dsa/array/Array.java) | `lk.kaushalya.dsa.array` | Fixed-capacity integer array with add, set, get, remove, find, and delete operations |

### Stacks

| Implementation | Package | Highlights |
|---|---|---|
| [`Stack`](src/main/java/lk/kaushalya/dsa/stack/Stack.java) | `lk.kaushalya.dsa.stack` | Dynamic integer stack with push, pop, peek, and automatic resizing |

### Queues

| Implementation | Package | Highlights |
|---|---|---|
| [`SimpleQueue`](src/main/java/lk/kaushalya/dsa/queue/SimpleQueue.java) | `lk.kaushalya.dsa.queue` | FIFO queue |
| [`CircularQueue`](src/main/java/lk/kaushalya/dsa/queue/CircularQueue.java) | `lk.kaushalya.dsa.queue` | Fixed-size circular FIFO queue |
| [`Deque`](src/main/java/lk/kaushalya/dsa/queue/Deque.java) | `lk.kaushalya.dsa.queue` | Insert and delete from both ends |
| [`PriorityQueue`](src/main/java/lk/kaushalya/dsa/queue/PriorityQueue.java) | `lk.kaushalya.dsa.queue` | Priority-based dequeue behavior |

### Linked Lists

| Implementation | Package | Highlights |
|---|---|---|
| [`SinglyLinkedList`](src/main/java/lk/kaushalya/dsa/linkedlist/SinglyLinkedList.java) | `lk.kaushalya.dsa.linkedlist` | Integer singly linked list |
| [`SinglyCircularLinkedList`](src/main/java/lk/kaushalya/dsa/linkedlist/SinglyCircularLinkedList.java) | `lk.kaushalya.dsa.linkedlist` | Generic singly circular linked list |
| [`DoublyLinkedList`](src/main/java/lk/kaushalya/dsa/linkedlist/DoublyLinkedList.java) | `lk.kaushalya.dsa.linkedlist` | Generic doubly linked list |
| [`DoublyCircularLinkedList`](src/main/java/lk/kaushalya/dsa/linkedlist/DoublyCircularLinkedList.java) | `lk.kaushalya.dsa.linkedlist` | Generic doubly circular linked list |

### Trees

| Implementation | Package | Highlights |
|---|---|---|
| [`BinaryTree`](src/main/java/lk/kaushalya/dsa/tree/BinaryTree.java) | `lk.kaushalya.dsa.tree` | Generic binary tree with traversal, search, size, and height operations |
| [`BinarySearchTree`](src/main/java/lk/kaushalya/dsa/tree/BinarySearchTree.java) | `lk.kaushalya.dsa.tree` | Generic ordered binary search tree |
| [`AVLTree`](src/main/java/lk/kaushalya/dsa/tree/AVLTree.java) | `lk.kaushalya.dsa.tree` | Self-balancing AVL tree |
| [`BST`](src/main/java/lk/kaushalya/dsa/tree/sort/BST.java) | `lk.kaushalya.dsa.tree.sort` | Generic BST supporting search, find-min, find-max, delete, and clear |
| [`BSTComparator`](src/main/java/lk/kaushalya/dsa/tree/sort/BSTComparator.java) | `lk.kaushalya.dsa.tree.sort` | Comparator-based generic binary search tree |

## Theory

> **n** represents the number of elements currently stored in a data structure.

### Array

An array stores elements in contiguous memory locations and identifies each element by an index. This repository's `Array` implementation is fixed in capacity and performs operations by shifting elements when data is inserted or removed.

| Operation | Average Complexity | Description |
|---|---:|---|
| Access by index | O(1) | Directly calculates and reads the element location |
| Add at end | O(1) | Inserts when the fixed capacity is not full |
| Insert at index | O(n) | Existing elements are shifted to make space |
| Remove / delete | O(n) | Elements after the removed index are shifted |
| Linear search | O(n) | Elements are checked sequentially |

**Key idea:** Arrays provide fast indexed access, but insertion and deletion in the middle can be expensive.

### Stack

A stack follows the **Last-In, First-Out (LIFO)** principle. The most recently added element is the first one to leave. This implementation automatically doubles its array capacity when it becomes full.

| Operation | Complexity | Description |
|---|---:|---|
| Push | Amortized O(1) | Adds an element to the top |
| Pop | O(1) | Removes the top element |
| Peek | O(1) | Views the top element without removing it |
| Search | O(n) | Not a primary stack operation |

**Key idea:** Stacks are useful for function calls, expression evaluation, undo systems, parsing, and backtracking.

### Queues

A queue follows the **First-In, First-Out (FIFO)** principle: the element inserted first is removed first.

#### Simple Queue

A simple queue uses a fixed array and maintains front and rear positions.

| Operation | Complexity |
|---|---:|
| Enqueue | O(1) |
| Dequeue | O(1) |
| Peek | O(1) |

#### Circular Queue

A circular queue connects the end of the array back to the beginning, reusing space released by dequeue operations.

| Operation | Complexity |
|---|---:|
| Enqueue | O(1) |
| Dequeue | O(1) |
| Peek | O(1) |

#### Deque

A **double-ended queue** allows insertion and deletion at both the front and rear. It can behave as a stack or a queue depending on which operations are used.

| Operation | Complexity |
|---|---:|
| Insert/Delete at front | O(1) |
| Insert/Delete at rear | O(1) |

#### Priority Queue

A priority queue removes elements according to priority rather than strictly by insertion order. This repository assigns a priority when enqueueing and dequeues the next highest-priority item first.

| Operation | Complexity | Description |
|---|---:|---|
| Enqueue | O(1) | Adds an element and its priority |
| Dequeue | O(n) | Finds the element with the required priority |

### Linked Lists

A linked list contains nodes that store data and references to other nodes. Unlike arrays, it does not require contiguous memory, and elements can be inserted or removed without shifting all remaining elements.

#### Singly Linked List

Each node contains data and a link to the next node. Traversal is possible in only one direction.

| Operation | Complexity |
|---|---:|
| Access by index | O(n) |
| Insert at beginning | O(1) |
| Insert at end | O(n) |
| Remove first | O(1) |
| Remove end | O(n) |
| Search | O(n) |

#### Doubly Linked List

Each node contains links to both the previous and next nodes. This enables bidirectional traversal and simplifies operations near the last node.

| Operation | Complexity |
|---|---:|
| Access by index | O(n) |
| Insert at beginning/end | O(1) |
| Remove first/last | O(1) |
| Search | O(n) |

#### Circular Linked Lists

In circular singly and doubly linked lists, the last node points back to the first node. This makes circular traversal possible and is useful for repeated cycles, such as round-robin scheduling.

| Operation | Complexity |
|---|---:|
| Access | O(n) |
| Insert at beginning | O(1) |
| Insert at end | O(n) |
| Remove | O(n) for a searched index |
| Search | O(n) |

### Binary Tree

A binary tree is a hierarchical structure in which every node can have at most two children: a left child and a right child.

Common traversal methods are:

- **In-order:** left subtree, root, right subtree
- **Pre-order:** root, left subtree, right subtree
- **Post-order:** left subtree, right subtree, root

| Operation | Worst-Case Complexity | Description |
|---|---:|---|
| Search | O(n) | A general binary tree does not require ordered values |
| Insert | O(n) | Traversal may be needed to find the insertion position |
| Traversal | O(n) | Every node is visited once |
| Height | O(n) | The full tree may need to be examined |

### Binary Search Tree

A binary search tree maintains an ordering rule: for a node, all values in the left subtree are smaller and all values in the right subtree are greater according to the chosen comparison.

| Operation | Average | Worst Case |
|---|---:|---:|
| Search | O(log n) | O(n) |
| Insert | O(log n) | O(n) |
| Delete | O(log n) | O(n) |

The worst case occurs when the tree becomes skewed, such as inserting values in sorted order.

### AVL Tree

An AVL tree is a height-balanced binary search tree. After insertion or deletion, it calculates node balance factors and performs rotations to keep the height difference between left and right subtrees at most one.

| Operation | Complexity |
|---|---:|
| Search | O(log n) |
| Insert | O(log n) |
| Delete | O(log n) |
| Traversal | O(n) |

**Key idea:** AVL balancing provides guaranteed logarithmic search, insertion, and deletion, at the cost of extra work for rotations.

### BST with Sorting and Comparator Support

The repository also contains `BST` and `BSTComparator` implementations for ordered data. `BST` uses comparable values, while `BSTComparator` allows custom comparison logic.

| Operation | Average | Worst Case |
|---|---:|---:|
| Search | O(log n) | O(n) |
| Insert | O(log n) | O(n) |
| Delete | O(log n) | O(n) |
| Find minimum/maximum | O(log n) | O(n) |

## Project Structure

```text
DSA/
├── src/
│   ├── main/java/lk/kaushalya/dsa/
│   │   ├── array/
│   │   ├── linkedlist/
│   │   ├── queue/
│   │   ├── stack/
│   │   └── tree/
│   └── test/java/lk/kaushalya/dsa/
│       ├── array/
│       ├── linkedlist/
│       ├── queue/
│       ├── stack/
│       └── tree/
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- [Java JDK 17](https://www.oracle.com/java/technologies/downloads/) or newer
- [Apache Maven](https://maven.apache.org/download.cgi)
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code

### Clone the Repository

```bash
git clone https://github.com/Sahan-Kaushalya/DSA.git
cd DSA
```

## Building the Project

Compile the source code:

```bash
mvn clean compile
```

Compile and run the Maven test phase:

```bash
mvn test
```

Create an executable JAR artifact:

```bash
mvn clean package
```

## Running Examples

The repository includes runnable `main` classes under `src/test/java`. Run one from the IDE, or execute its compiled class with Maven-generated class output:

```bash
mvn clean compile
java -cp "target/classes;target/test-classes" lk.kaushalya.dsa.array.Test
```

On Linux/macOS, replace the semicolon in the classpath with a colon:

```bash
java -cp "target/classes:target/test-classes" lk.kaushalya.dsa.array.Test
```

Other example entry points include:

- `lk.kaushalya.dsa.stack.Test`
- `lk.kaushalya.dsa.queue.TestSimple`
- `lk.kaushalya.dsa.queue.TestCircular`
- `lk.kaushalya.dsa.queue.TestDeque`
- `lk.kaushalya.dsa.queue.TestPriority`
- `lk.kaushalya.dsa.linkedlist.SinglyTest`
- `lk.kaushalya.dsa.linkedlist.DoublyTest`
- `lk.kaushalya.dsa.linkedlist.SinglyCircularTest`
- `lk.kaushalya.dsa.linkedlist.DoublyCircularTest`
- `lk.kaushalya.dsa.tree.BinaryTreeTest`
- `lk.kaushalya.dsa.tree.BinarySearchTreeTest`
- `lk.kaushalya.dsa.tree.AVLTreeTest`
- `lk.kaushalya.dsa.tree.sort.BSTTest`

## Usage Examples

### Array

```java
Array array = new Array();
array.add(10);
array.add(20);
array.add(2, 15);

System.out.println(array); // Data: [10, 15, 20]
System.out.println(array.find(15)); // 1
```

### Stack

```java
Stack stack = new Stack();
stack.push(10);
stack.push(20);

System.out.println(stack.peek()); // 20
System.out.println(stack.pop());  // 20
```

### Linked List

```java
SinglyLinkedList list = new SinglyLinkedList();
list.add(10);
list.add(20);
list.addFirst(5);

System.out.println(list); // 5 -> 10 -> 20
```

### Binary Search Tree

```java
BinarySearchTree<Integer> tree = new BinarySearchTree<>();
tree.insert(50);
tree.insert(30);
tree.insert(70);

tree.inOrder();
System.out.println(tree.search(30)); // true
```

## Contributing

Contributions are welcome.

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/new-data-structure`
3. Make your changes and add or update example classes.
4. Compile and test with `mvn clean test`.
5. Commit and push your branch.
6. Open a pull request describing the change.

## Author

**Sahan Kaushalya**

- GitHub: [@Sahan-Kaushalya](https://github.com/Sahan-Kaushalya)

## License

A license is not currently specified in this repository. Please contact the author before using this project in commercial or redistributed work.
