class Node {
    int key, height;
    Node left, right;

    Node(int d) {
        key = d;
        height = 1;
    }
}

public class AVLTrees {
    Node root;

    // Utility: height
    int height(Node N) {
        if (N == null) return 0;
        return N.height;
    }

    // Utility: max
    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Right rotate
    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        // Return new root
        return x;
    }

    // Left rotate
    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        // Return new root
        return y;
    }

    // Get balance factor
    int getBalance(Node N) {
        if (N == null) return 0;
        return height(N.left) - height(N.right);
    }

    // Insert node
    Node insert(Node node, int key) {
        // Normal BST insertion
        if (node == null) return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else // Equal keys not allowed
            return node;

        // Update height
        node.height = 1 + max(height(node.left), height(node.right));

        // Get balance factor
        int balance = getBalance(node);

        // Balance cases
        if (balance > 1 && key < node.left.key) // LL
            return rightRotate(node);

        if (balance < -1 && key > node.right.key) // RR
            return leftRotate(node);

        if (balance > 1 && key > node.left.key) { // LR
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && key < node.right.key) { // RL
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Find min value node
    Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

    // Delete node
    Node deleteNode(Node root, int key) {
        if (root == null) return root;

        // BST delete
        if (key < root.key)
            root.left = deleteNode(root.left, key);
        else if (key > root.key)
            root.right = deleteNode(root.right, key);
        else {
            // Node with one child or no child
            if ((root.left == null) || (root.right == null)) {
                Node temp = (root.left != null) ? root.left : root.right;

                if (temp == null) {
                    temp = root;
                    root = null;
                } else {
                    root = temp; // Copy contents
                }
            } else {
                // Node with two children
                Node temp = minValueNode(root.right);
                root.key = temp.key;
                root.right = deleteNode(root.right, temp.key);
            }
        }

        if (root == null) return root;

        // Update height
        root.height = 1 + max(height(root.left), height(root.right));

        // Get balance
        int balance = getBalance(root);

        // Balance cases
        if (balance > 1 && getBalance(root.left) >= 0) // LL
            return rightRotate(root);

        if (balance > 1 && getBalance(root.left) < 0) { // LR
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && getBalance(root.right) <= 0) // RR
            return leftRotate(root);

        if (balance < -1 && getBalance(root.right) > 0) { // RL
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // Inorder traversal
    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }

    // Driver code
    public static void main(String[] args) {
        AVLTrees tree = new AVLTrees();

        tree.root = tree.insert(tree.root, 10);
        tree.root = tree.insert(tree.root, 20);
        tree.root = tree.insert(tree.root, 30);
        tree.root = tree.insert(tree.root, 40);
        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 25);

        System.out.println("Inorder traversal of AVL tree:");
        tree.inorder(tree.root);
        System.out.println();

        tree.root = tree.deleteNode(tree.root, 40);

        System.out.println("Inorder traversal after deletion:");
        tree.inorder(tree.root);
        System.out.println();
    }
}
