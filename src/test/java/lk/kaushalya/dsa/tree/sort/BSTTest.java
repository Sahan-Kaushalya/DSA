package lk.kaushalya.dsa.tree.sort;

public class BSTTest {
    public static void main(String[] args) {
        BST<Integer> bst = new BST<>();

        // Insert values into the BST
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        // Search for values in the BST
        System.out.println("Searching for 40: " + bst.search(40)); // true
        System.out.println("Searching for 90: " + bst.search(90)); // false

        // Get values from the BST
        System.out.println("Getting value 60: " + bst.getValue(60)); // 60
        System.out.println("Getting value 100: " + bst.getValue(100)); // null

        // Find minimum and maximum values in the BST
        System.out.println("Minimum value in BST: " + bst.findMin()); // 20
        System.out.println("Maximum value in BST: " + bst.findMax()); // 80

        // Delete a value from the BST
        bst.delete(20); // Deleting leaf node
        System.out.println("Searching for 20 after deletion: " + bst.search(20)); // false
        System.out.println("Minimum value in BST after deletion: " + bst.findMin()); // 30
        System.out.println("Maximum value in BST after deletion: " + bst.findMax()); // 80

    }
}
