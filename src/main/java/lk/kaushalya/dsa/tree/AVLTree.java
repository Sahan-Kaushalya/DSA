package lk.kaushalya.dsa.tree;

public class AVLTree {
    private Node root;

    // get height of the node
    private int height(Node node) {
        if (node == null) {
            return 0;
        }

        return node.height;
    }

    //get balance factor
    private int getBalance(Node node) {
        if (node == null) {
            return 0;
        }
        return height(node.left) - height(node.right);
    }

    private int max(int a, int b) {
        //return (a > b) ? a : b;
        return Math.max(a, b);
    }

    // insert
    public void insert(int value) {
        root = insert(root, value);
    }

    // Right rotation (LL case)
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node temp = x.right;

        // Perform rotation
        x.right = y;
        y.left = temp;

        // Update heights
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        // Return new root
        return x;
    }

    // Left rotation (RR case)
    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node temp = y.left;

        // Perform rotation
        y.left = x;
        x.right = temp;

        // Update heights
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        // Return new root
        return y;
    }

    private Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.data) {
            node.left = insert(node.left, value);
        } else if (value > node.data) {
            node.right = insert(node.right, value);
        } else {
            return node; // Duplicate values are not allowed

        }

        node.height = 1 + max(height(node.left), height(node.right));
        System.out.println("HEIGHT AFTER INSERTING " + value + "| H -> " + node.height + " | BALANCE: " + getBalance(node));

        int balance = getBalance(node);

        // LL case
        if (balance > 1 && value < node.left.data) {
            // rotate RIGHT
            node = rotateRight(node);
            System.out.println(">>>> Rotating RIGHT for LL case after inserting " + value + " -> Balance: " + getBalance(node));
        }

        // RR case
        if (balance < -1 && value > node.right.data) {
            // rotate LEFT
            node = rotateLeft(node);
            System.out.println(">>>> Rotating LEFT for RR case after inserting " + value + " -> Balance: " + getBalance(node));
        }

        // LR case
        if (balance > 1 && value > node.left.data) {
            // 1st rotate LEFT
            node.left = rotateLeft(node.left);
            // 2nd rotate RIGHT
            node = rotateRight(node);
            System.out.println(">>>> Rotating LEFT, then RIGHT for LR case after inserting " + value + " -> Balance: " + getBalance(node));
        }

        //RL case
        if (balance < -1 && value < node.right.data) {
            // 1st rotate RIGHT
            node.right = rotateRight(node.right);
            // 2nd rotate LEFT
            node = rotateLeft(node);
            System.out.println(">>>> Rotating RIGHT, then LEFT for RL case after inserting " + value + " -> Balance: " + getBalance(node));
        }

        return node;
    }

    // Perform in-order traversal of the AVL tree and print the elements
    public void inOrder() {
        StringBuilder result = new StringBuilder();
        inOrder(root, result);
        System.out.println(result);
    }

    private void inOrder(Node current, StringBuilder result) {
        if (current == null) {
            return;
        }

        inOrder(current.left, result);

        if (result.length() > 0) {
            result.append(", ");
        }

        result.append(current.data);
        inOrder(current.right, result);
    }

    // Perform pre-order traversal of the AVL tree and print the elements
    public void preOrder() {
        StringBuilder result = new StringBuilder();
        preOrder(root, result);
        System.out.println(result);
    }

    private void preOrder(Node current, StringBuilder result) {
        if (current == null) {
            return;
        }

        if (result.length() > 0) {
            result.append(", ");
        }

        result.append(current.data);
        preOrder(current.left, result);
        preOrder(current.right, result);
    }

    // Delete a node from the AVL tree
    public void delete(int value) {
        root = delete(root, value);
    }

    private Node delete(Node node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.data) {
            node.left = delete(node.left, value);
        } else if (value > node.data) {
            node.right = delete(node.right, value);
        } else {

            // No child or one child
            if (node.left == null || node.right == null) {

                Node temp;

                // One child case
                if (node.left != null) {
                    temp = node.left;
                } else {
                    temp = node.right;
                }

                // No child case
                if (temp == null) {
                    node = null;
                } else {
                    node = temp;
                }
            } else {
                Node temp = findMin(node.right);
                node.data = temp.data;
                node.right = delete(node.right, temp.data);
            }
        }

        if (node == null) {
            return null;
        }

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL case
        if (balance > 1 && getBalance(node.left) >= 0) {
            node = rotateRight(node);
            System.out.println(">>>> Rotating RIGHT for LL case after deleting " + value + " -> Balance: " + getBalance(node));
        }

        // LR case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            node = rotateRight(node);
            System.out.println(">>>> Rotating LEFT, then RIGHT for LR case after deleting " + value + " -> Balance: " + getBalance(node));
        }

        // RR case
        if (balance < -1 && getBalance(node.right) <= 0) {
            node = rotateLeft(node);
            System.out.println(">>>> Rotating LEFT for RR case after deleting " + value + " -> Balance: " + getBalance(node));
        }

        // RL case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            node = rotateLeft(node);
            System.out.println(">>>> Rotating RIGHT, then LEFT for RL case after deleting " + value + " -> Balance: " + getBalance(node));
        }

        return node;
    }

    // Find the node with the minimum value in the AVL tree
    private Node findMin(Node current) {
        if (current == null) {
            return null;
        }

        while (current.left != null) {
            current = current.left;
        }

        System.out.println("Minimum value : " + current.data);
        return current;
    }

    class Node {
        int data;
        int height;

        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }
}
