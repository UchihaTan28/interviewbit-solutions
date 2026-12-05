public class Solution {
    // A, B, C should be sorted non-decreasing
    public int minimize(final int[] A, final int[] B, final int[] C) {
        int i = 0, j = 0, k = 0;
        int ans = Integer.MAX_VALUE;

        while (i < A.length && j < B.length && k < C.length) {
            int x = A[i], y = B[j], z = C[k];

            int max = Math.max(x, Math.max(y, z));
            int min = Math.min(x, Math.min(y, z));
            ans = Math.min(ans, max - min);

            // Move the pointer at the current minimum value
            if (min == x) {
                i++;
            } else if (min == y) {
                j++;
            } else {
                k++;
            }
        }
        return ans;
    }
}