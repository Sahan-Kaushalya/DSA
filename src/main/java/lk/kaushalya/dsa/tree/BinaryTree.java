package lk.kaushalya.dsa.tree;

public class BinaryTree<T> {
    Node<T> root;

    public void insert(T value) {
        root = insert(root, value, 0);
    }

    // Recursively insert a value into the binary tree
    private Node<T> insert(Node<T> node, T value, int level) {
        if (node == null) {
            return new Node<>(value);
        }

        if (level % 2 == 0) {
            System.out.println("Inserting " + value + " to the left of " + node.data);
            node.left = insert(node.left, value, level + 1);
        } else {
            System.out.println("Inserting " + value + " to the right of " + node.data);
            node.right = insert(node.right, value, level + 1);
        }

        return node;
    }

    public void inOrderTraversal() {
        inOrderTraversal(root);
        System.out.println();
    }

    private void inOrderTraversal(Node<T> node){
        if(node == null){
            return;
        }
         inOrderTraversal(node.left);
         System.out.print(node.data + " ");
         inOrderTraversal(node.right);
    }

    class Node<T> {
        private T data;
        private Node<T> left, right;

        public Node(T data) {
            this.data = data;
        }
    }
}


