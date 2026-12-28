class Solution {
        public int[] rearrangeArray(int[] A, long k) {
        int n = A.length, j = 0;
        for (int i = 1; i < n; ++i)
            if (A[i] < A[j]) j = i;
        int t = A[0]; A[0] = A[j]; A[j] = t;
        j = 0;
        for (int i = 1; i < n; ++i)
            if (A[i] > A[j]) j = i;
        t = A[n - 1]; A[n - 1] = A[j]; A[j] = t;
        for (int i = 0; i < n; ++i) {
            k -= A[i];
            if (k == 0) {
                if (i == n - 1 || A[0] == A[n - 1])
                    return new int[0];
                j = A[i] < A[n - 1] ? i : 0;
                t = A[j]; A[j] = A[n - 1]; A[n - 1] = t;
                break;
            }
        }
        return A;
    }
}