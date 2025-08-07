public class SegmentTree {
    static int[] tree;  // Array to store the segment tree

    // Initialize the segment tree array with 4 * n size
    public static void init(int n) {
        // Max size of segment tree is 4 * n
        tree = new int[4 * n];
    }

    // Function to build the segment tree
    // i = current index in tree[], start and end = range of original array this node covers
    public static int buildST(int[] arr, int i, int start, int end) {
        // Base case: if it's a leaf node (single element)
        if (start == end) {
            tree[i] = arr[start]; // store the value directly
            return tree[i];
        }

        // Recursive case: build left and right subtrees
        int mid = (start + end) / 2;

        // Build left subtree for range [start, mid]
        int leftSum = buildST(arr, 2 * i + 1, start, mid);

        // Build right subtree for range [mid+1, end]
        int rightSum = buildST(arr, 2 * i + 2, mid + 1, end);

        // Current node's value is sum of left and right children
        tree[i] = leftSum + rightSum;
        return tree[i];
    }

    // Main method to test the segment tree build
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 }; // Input array
        int n = arr.length;

        init(n);              // Step 1: Initialize tree array
        buildST(arr, 0, 0, n-1); // Step 2: Build the segment tree from the input array

        // Step 3: Print the segment tree array (not in range order, but in internal array form)
        System.out.println("Segment Tree Array:");
        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }
    }
}
