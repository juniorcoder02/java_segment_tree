public class SumOfNumbersInRange {
    static int[] tree;  // Segment tree array to store range sums

    // Step 1: Initialize the segment tree array
    public static void init(int n) {
        tree = new int[4 * n]; // Maximum size of segment tree = 4 * n
    }

    // Step 2: Build the segment tree
    // i = current index in tree[], start and end = current range in original array
    public static int buildST(int[] arr, int i, int start, int end) {
        if (start == end) {
            // Leaf node: store value directly
            tree[i] = arr[start];
            return arr[start];
        }

        // Internal node: split range into left and right halves
        int mid = (start + end) / 2;

        // Build left and right subtrees
        int left = buildST(arr, 2 * i + 1, start, mid);
        int right = buildST(arr, 2 * i + 2, mid + 1, end);

        // Store sum of left and right children
        tree[i] = left + right;
        return tree[i];
    }

    // Step 3: Get the sum in range [qi, qj]
    public static int getSum(int[] arr, int qi, int qj) {
        int n = arr.length;
        return getSumUtil(0, 0, n - 1, qi, qj);
    }

    // Step 4: Utility to get sum recursively using the tree
    // i = index in segment tree, si to sj = current segment range
    public static int getSumUtil(int i, int si, int sj, int qi, int qj) {
        // Case 1: Non-overlapping
        if (qj < si || qi > sj) {
            return 0;
        }

        // Case 2: Complete overlap
        if (si >= qi && sj <= qj) {
            return tree[i];
        }

        // Case 3: Partial overlap → query left and right halves
        int mid = (si + sj) / 2;
        int left = getSumUtil(2 * i + 1, si, mid, qi, qj);
        int right = getSumUtil(2 * i + 2, mid + 1, sj, qi, qj);

        return left + right;
    }

    // Step 5: Main method to test the segment tree
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 }; // Input array
        int n = arr.length;

        init(n);                        // Initialize tree array
        buildST(arr, 0, 0, n - 1);      // Build segment tree from array

        // Print the segment tree array (internal structure)
        System.out.println("Segment Tree Array:");
        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();

        // Query the sum in range [2, 5] → 3+4+5+6 = 18
        System.out.println("Sum from index 2 to 5: " + getSum(arr, 2, 5));
    }
}
