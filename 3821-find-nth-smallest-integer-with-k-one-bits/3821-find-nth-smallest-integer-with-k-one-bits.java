class Solution {
    public long nthSmallest(long n, int k) {
        long num = 0;
        long currComb = 1;
        long totalComb = 1;

        int lvl;
        for (lvl = k; n > totalComb; lvl++) {
            currComb = (currComb * lvl) / (lvl - k + 1);
            totalComb += currComb;
        }

        while (true) {
            totalComb -= currComb;
            lvl--;
            if (n > totalComb) {
                n -= totalComb;
                num |= (1L << lvl);
                k--;
                if (k == 0) return num;
                totalComb = currComb;
                currComb = (currComb * k) / lvl;
            } else currComb = (currComb * (lvl - k + 1)) / lvl;
        }
    }
}