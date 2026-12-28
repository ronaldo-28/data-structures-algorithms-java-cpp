class Solution {
    public long totalScore(int hp, int[] damage, int[] requirement) {
        int n = damage.length;
        int[] dmg = new int[n+1];
        for(int i=0;i<n;i++)dmg[i+1] = dmg[i]+damage[i];

        long out = 0;
        for(int i=1;i<=n;i++){
            int c = requirement[i-1] + dmg[i] - hp;
            if(c<=0){out+=i;continue;}
            int indx = helper(dmg, i, c);
            out+=i-indx;
        }
        return out;
    }
    private int helper(int[] pref, int r, int target){
        int l = 1;
        while(l<r){
            int mid = (l + r) >>> 1;
            if(pref[mid]>=target)r=mid;
            else l = mid+1;
        }
        return l;
    }
}