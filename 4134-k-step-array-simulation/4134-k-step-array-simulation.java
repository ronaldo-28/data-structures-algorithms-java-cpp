class Solution {
        public int[] simulateArray(int[] A, int k) {
        int n = A.length;
        int[] a = new int[n + 4];
        a[0] = a[1] = Integer.MAX_VALUE;
        a[n + 2] = a[n + 3] = Integer.MIN_VALUE;
        System.arraycopy(A, 0, a, 2, n);
        for (int i = 2; i < n + 2; i++) {
            if (a[i - 1] < a[i] && a[i] > a[i + 1]) {
                A[i - 2] += k;
            } else if (a[i - 1] >= a[i] && a[i] <= a[i + 1]) {
                A[i - 2] -= k;
            } else if ((a[i - 1] < a[i] && a[i] == a[i + 1] && a[i + 1] <= a[i + 2]) ||
                       (a[i - 2] >= a[i - 1] && a[i - 1] == a[i] && a[i] > a[i + 1])) {
                A[i - 2] += k - 1;
            }
        }
        return A;
    }
}