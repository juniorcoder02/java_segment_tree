public class MaxElementQueries {
    static int[] tree;

    // Initialize the segment tree array
    public static void init(int n) {
        tree = new int[4 * n]; // Safe size for segment tree
    }

    // Build the segment tree to store max in each segment
    public static void buildST(int[] arr, int i, int si, int sj) {
        if (si == sj) {
            // Leaf node: single element
            tree[i] = arr[si];
            return;
        }

        int mid = (si + sj) / 2;

        // Build left and right subtrees
        buildST(arr, 2 * i + 1, si, mid);
        buildST(arr, 2 * i + 2, mid + 1, sj);

        // Internal node = max of left and right children
        tree[i] = Math.max(tree[2 * i + 1], tree[2 * i + 2]);
    }

    // Public method to get max in range [qi, qj]
    public static int getMax(int[] arr, int qi, int qj) {
        int n = arr.length;
        return getMaxUtil(0, 0, n - 1, qi, qj);
    }

    // Utility to recursively find max in range [qi, qj]
    public static int getMaxUtil(int i, int si, int sj, int qi, int qj) {
        // No overlap
        if (si > qj || sj < qi) {
            return Integer.MIN_VALUE;
        }

        // Complete overlap
        if (si >= qi && sj <= qj) {
            return tree[i];
        }

        // Partial overlap → check left and right children
        int mid = (si + sj) / 2;
        int leftAns = getMaxUtil(2 * i + 1, si, mid, qi, qj);
        int rightAns = getMaxUtil(2 * i + 2, mid + 1, sj, qi, qj);

        return Math.max(leftAns, rightAns);
    }

    // Public method to update an index with a new value
    public static void update(int[] arr, int idx, int newVal) {
        arr[idx] = newVal;
        int n = arr.length;
        updateUtil(0, 0, n - 1, idx, newVal);
    }

    // Corrected utility method for updating segment tree
    public static void updateUtil(int i, int si, int sj, int idx, int newVal) {
        if (idx < si || idx > sj) {
            return; // Out of current segment range
        }

        if (si == sj) {
            // Leaf node update
            tree[i] = newVal;
            return;
        }

        int mid = (si + sj) / 2;

        // Update left or right subtree
        updateUtil(2 * i + 1, si, mid, idx, newVal);
        updateUtil(2 * i + 2, mid + 1, sj, idx, newVal);

        // After child updates, fix current node
        tree[i] = Math.max(tree[2 * i + 1], tree[2 * i + 2]);
    }

    // Main method to test
    public static void main(String[] args) {
        // Array for which we want to handle range max queries and updates
        int[] arr = { 6, 8, -1, 2, 17, 1, 3, 2, 4 };
        int n = arr.length;

        init(n);                       // Initialize segment tree array
        buildST(arr, 0, 0, n - 1);     // Build segment tree

        // Print the segment tree (for visualization)
        System.out.println("Segment Tree:");
        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();

        // Query max in range [2, 5]
        int max = getMax(arr, 2, 5);
        System.out.println("Max in range [2,5]: " + max);  // Should print 17

        // Update index 2 to value 20
        update(arr, 2, 20);

        // Query again after update
        max = getMax(arr, 2, 5);
        System.out.println("After updating index 2 to 20, max in range [2,5]: " + max);  // Should print 20
    }
}
