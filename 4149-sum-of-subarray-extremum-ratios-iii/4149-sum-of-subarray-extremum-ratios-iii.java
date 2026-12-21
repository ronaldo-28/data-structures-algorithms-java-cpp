class Solution {
    public long extremumRatioSum(int[] A) {
        long res = 0;
        int c = 0;
        for (int i = 0; i < A.length; i++) {
            if (i > 0 && A[i] == A[i - 1]) {
                c++;
            } else {
                c = 1;
            }
            res += c;
        }
        return res;
    }
}