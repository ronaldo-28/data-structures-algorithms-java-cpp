class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int t = 0;
        for (; numChildren >= 12 - Math.min(4, numAdults); t += 5) {
            int adults = Math.min(4, numAdults);
            numChildren -= 12 - adults;
            numAdults -= adults;
        }
        return t;
    }
}