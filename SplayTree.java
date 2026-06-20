class Node {
    int key;
    Node left, right;

    Node(int key) {
        this.key = key;
    }
}

class SplayTree {

    Node root;

    // Right Rotation
    Node rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    // Left Rotation
    Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    // Splay Operation
    Node splay(Node root, int key) {

        if (root == null || root.key == key)
            return root;

        // Key in left subtree
        if (key < root.key) {

            if (root.left == null)
                return root;

            // Zig-Zig
            if (key < root.left.key) {
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root);
            }

            // Zig-Zag
            else if (key > root.left.key) {
                root.left.right = splay(root.left.right, key);

                if (root.left.right != null)
                    root.left = leftRotate(root.left);
            }

            return (root.left == null) ? root : rightRotate(root);
        }

        // Key in right subtree
        else {

            if (root.right == null)
                return root;

            // Zag-Zag
            if (key > root.right.key) {
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root);
            }

            // Zag-Zig
            else if (key < root.right.key) {
                root.right.left = splay(root.right.left, key);

                if (root.right.left != null)
                    root.right = rightRotate(root.right);
            }

            return (root.right == null) ? root : leftRotate(root);
        }
    }

    // Insert
    Node insert(Node root, int key) {

        if (root == null)
            return new Node(key);

        root = splay(root, key);

        if (root.key == key)
            return root;

        Node newNode = new Node(key);

        if (key < root.key) {
            newNode.right = root;
            newNode.left = root.left;
            root.left = null;
        } else {
            newNode.left = root;
            newNode.right = root.right;
            root.right = null;
        }

        return newNode;
    }

    // Search
    void search(int key) {
        root = splay(root, key);

        if (root != null && root.key == key)
            System.out.println("Profile Found: " + key);
        else
            System.out.println("Profile Not Found");
    }

    // Inorder Traversal
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        SplayTree tree = new SplayTree();

        tree.root = tree.insert(tree.root, 100);
        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 200);
        tree.root = tree.insert(tree.root, 40);
        tree.root = tree.insert(tree.root, 30);

        System.out.println("Inorder Traversal:");
        tree.inorder(tree.root);

        System.out.println("\n\nSearching 30...");
        tree.search(30);

        System.out.println("Root after splaying: " + tree.root.key);
    }
}