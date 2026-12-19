class Solution {

    private static final boolean[] sieve = new boolean[1001];
    static {
        sieve[0] = true;
        sieve[1] = true;
        for(int i = 2; i < 1001; i++) {
            if(!sieve[i]) {
                int j = 2 * i;
                while(j < 1001) {
                    sieve[j] = true;
                    j += i;
                }
            }
        }
    }

    public int sumOfPrimesInRange(int n) {

        int tmpN = n;
        int revN = 0;
        while(tmpN != 0) {
            revN = 10 * revN + tmpN % 10;
            tmpN /= 10;
        } 

        int max = Math.max(n, revN);
        int min = Math.min(n, revN);

        int primes = 0;
        for(int i = min; i <= max; i++) {
            if(!sieve[i]) {
                primes += i;
            }
        }

        return primes;
    }
}