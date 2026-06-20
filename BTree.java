class BTreeNode {

    int t;
    int keys[];
    int n;
    BTreeNode children[];
    boolean leaf;

    BTreeNode(int t, boolean leaf) {

        this.t = t;
        this.leaf = leaf;

        keys = new int[2 * t - 1];
        children = new BTreeNode[2 * t];

        n = 0;
    }

    // Traverse
    void traverse() {

        int i;

        for (i = 0; i < n; i++) {

            if (!leaf)
                children[i].traverse();

            System.out.print(keys[i] + " ");
        }

        if (!leaf)
            children[i].traverse();
    }

    // Search
    BTreeNode search(int k) {

        int i = 0;

        while (i < n && k > keys[i])
            i++;

        if (i < n && keys[i] == k)
            return this;

        if (leaf)
            return null;

        return children[i].search(k);
    }

    // Insert when node not full
    void insertNonFull(int k) {

        int i = n - 1;

        if (leaf) {

            while (i >= 0 && keys[i] > k) {

                keys[i + 1] = keys[i];
                i--;
            }

            keys[i + 1] = k;
            n++;

            System.out.println("Inserted key " + k + " into leaf node");
        }

        else {

            while (i >= 0 && keys[i] > k)
                i--;

            if (children[i + 1].n == 2 * t - 1) {

                System.out.println(
                    "Child node full while inserting " + k
                );

                splitChild(i + 1, children[i + 1]);

                if (keys[i + 1] < k)
                    i++;
            }

            children[i + 1].insertNonFull(k);
        }
    }

    // Split child
    void splitChild(int i, BTreeNode y) {

        System.out.println(
            "Splitting node..."
        );

        BTreeNode z = new BTreeNode(y.t, y.leaf);

        z.n = t - 1;

        for (int j = 0; j < t - 1; j++)
            z.keys[j] = y.keys[j + t];

        if (!y.leaf) {

            for (int j = 0; j < t; j++)
                z.children[j] = y.children[j + t];
        }

        y.n = t - 1;

        for (int j = n; j >= i + 1; j--)
            children[j + 1] = children[j];

        children[i + 1] = z;

        for (int j = n - 1; j >= i; j--)
            keys[j + 1] = keys[j];

        keys[i] = y.keys[t - 1];

        n++;

        System.out.println(
            "Middle key promoted to parent: "
            + y.keys[t - 1]
        );
    }
}

class BTree {

    BTreeNode root;
    int t;

    BTree(int t) {

        this.t = t;
        root = null;
    }

    // Traverse
    void traverse() {

        if (root != null)
            root.traverse();
    }

    // Search
    BTreeNode search(int k) {

        if (root == null)
            return null;

        return root.search(k);
    }

    // Insert
    void insert(int k) {

        System.out.println(
            "\nInserting key: " + k
        );

        if (root == null) {

            root = new BTreeNode(t, true);

            root.keys[0] = k;
            root.n = 1;

            System.out.println(
                "Created root node with key " + k
            );
        }

        else {

            if (root.n == 2 * t - 1) {

                System.out.println(
                    "Root is full. Root split required."
                );

                BTreeNode s = new BTreeNode(t, false);

                s.children[0] = root;

                s.splitChild(0, root);

                int i = 0;

                if (s.keys[0] < k)
                    i++;

                s.children[i].insertNonFull(k);

                root = s;

                System.out.println(
                    "New root created after split."
                );
            }

            else
                root.insertNonFull(k);
        }
    }

    public static void main(String[] args) {

        BTree tree = new BTree(3);

        int arr[] = {
            10, 20, 5, 6, 12, 30, 7, 17
        };

        for (int x : arr)
            tree.insert(x);

        System.out.println(
            "\nFinal Traversal of B-Tree:"
        );

        tree.traverse();

        int k = 12;

        System.out.println(
            "\n\nSearching key: " + k
        );

        if (tree.search(k) != null)
            System.out.println("Key Found");
        else
            System.out.println("Key Not Found");
    }
}