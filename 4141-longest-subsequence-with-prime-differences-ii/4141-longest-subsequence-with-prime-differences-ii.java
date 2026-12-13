class Solution {
    public int longestGoodSubsequence(int[] nums) {
        Map<Integer, int[]> map = new HashMap<>(), cache = new HashMap<>();
        Comparator<int[]> cmp = (a, b) -> a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(a[1], b[1]);
        TreeSet<int[]> even = new TreeSet<>(cmp), odd = new TreeSet<>(cmp);
        int eMod = 0, oMod = 0, ans = 1;
        for(int x : nums) {
            int best = 1;
            if((long) x - 2 >= Integer.MIN_VALUE && map.containsKey(x - 2)) best = Math.max(best, map.get(x - 2)[0] + 1);
            if ((long) x + 2 <= Integer.MAX_VALUE && map.containsKey(x + 2)) best = Math.max(best, map.get(x + 2)[0] + 1);
            boolean isEven = (x & 1) == 0;
            TreeSet<int[]> opp = isEven ? odd : even;
            int mod = isEven ? oMod : eMod;
            int oppBest = 0;
            int[] c =cache.get(x);
            if(c != null && c[0] == mod) {
                oppBest = c[1];
            } else {
                for(int[] p : opp) {
                if (isPrime(Math.abs((long) x - p[1]))) {
                    oppBest = p[0];
                    break;
                }            }
        }
        cache.put(x, new int[]{mod, oppBest});
    if(oppBest > 0) {
best = Math.max(best, oppBest + 1);
    }
ans = Math.max (ans, best);
int[] cur = map.get(x);
if(cur == null || best > cur[0]) {
    TreeSet<int[]> same = isEven ? even : odd;
    if(cur != null) {
        same.remove(cur);
    }
    int[] next = new int[]{best, x};
    map.put(x, next);
    same.add(next);
    if(isEven) {
        eMod++;
    }
    else
    {
        oMod++;
    }
    }
        }
return ans;
}
    
private boolean isPrime(long n) {
    if(n < 2) return false;
    if(n == 2|| n == 3) return true;
    if( n % 2 == 0 || n % 3 == 0) return false;
    for (long i = 5; i * i <= n; i += 6) {
        if(n % i == 0 || n % (i + 2) == 0) return false;
    }
    return true;
    }
}