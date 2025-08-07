public class UpdateOnST {
    static int[] tree; // Segment tree array

    // Step 1: Initialize the segment tree with size 4 * n
    public static void init(int n) {
        tree = new int[4 * n]; // 4*n is the safe size for the segment tree
    }

    // Step 2: Build the segment tree from the original array
    public static int buildST(int[] arr, int i, int start, int end) {
        // Base case: leaf node
        if (start == end) {
            tree[i] = arr[start]; // store the value in the tree
            return arr[start];
        }

        // Recursive case: split into left and right halves
        int mid = (start + end) / 2;

        // Build left subtree and right subtree
        int left = buildST(arr, 2 * i + 1, start, mid);
        int right = buildST(arr, 2 * i + 2, mid + 1, end);

        // Store the sum of left and right children
        tree[i] = left + right;
        return tree[i];
    }

    // Step 3: Public function to get sum of a range [qi, qj]
    public static int getSum(int[] arr, int qi, int qj) {
        int n = arr.length;
        return getSumUtil(0, 0, n - 1, qi, qj);
    }

    // Step 4: Utility function to calculate range sum using segment tree
    public static int getSumUtil(int i, int si, int sj, int qi, int qj) {
        // Case 1: No overlap
        if (qj < si || qi > sj) {
            return 0;
        }

        // Case 2: Complete overlap
        if (si >= qi && sj <= qj) {
            return tree[i];
        }

        // Case 3: Partial overlap
        int mid = (si + sj) / 2;
        int left = getSumUtil(2 * i + 1, si, mid, qi, qj);
        int right = getSumUtil(2 * i + 2, mid + 1, sj, qi, qj);

        return left + right;
    }

    // Step 5: Public function to update a value at index `idx` to `newVal`
    public static void update(int[] arr, int idx, int newVal) {
        int n = arr.length;

        // Calculate difference from old value
        int diff = newVal - arr[idx];

        // Update original array
        arr[idx] = newVal;

        // Update the segment tree using the difference
        updateUtil(0, 0, n - 1, idx, diff);
    }

    // Step 6: Utility function to update the segment tree
    public static void updateUtil(int i, int si, int sj, int idx, int diff) {
        // Out of range: no need to update
        if (idx < si || idx > sj) {
            return;
        }

        // Update current node
        tree[i] += diff;

        // If not a leaf node, update children
        if (si != sj) {
            int mid = (si + sj) / 2;
            updateUtil(2 * i + 1, si, mid, idx, diff);      // Left child
            updateUtil(2 * i + 2, mid + 1, sj, idx, diff);  // Right child
        }
    }

    // Main function to test segment tree build, sum query and update
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int n = arr.length;

        init(n);                          // Initialize the segment tree
        buildST(arr, 0, 0, n - 1);        // Build the segment tree

        // Print the segment tree
        System.out.println("Segment Tree:");
        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();

        // Query: sum from index 2 to 5 → 3 + 4 + 5 + 6 = 18
        System.out.println("Sum of range [2,5]: " + getSum(arr, 2, 5));

        // Update index 2 to new value 2 (was 3, so diff = -1)
        update(arr, 2, 2);

        // New query: sum from index 2 to 5 → 2 + 4 + 5 + 6 = 17
        System.out.println("After update, sum of range [2,5]: " + getSum(arr, 2, 5));
    }
}
