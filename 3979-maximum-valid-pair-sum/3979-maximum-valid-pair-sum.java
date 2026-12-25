class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int[] mavontelia=nums;
        int maxleft=mavontelia[0];
        int ans=0;
        for(int j=k;j<mavontelia.length;j++){
            maxleft=Math.max(maxleft,mavontelia[j-k]);
            ans=Math.max(ans,maxleft+mavontelia[j]);
        }
        return ans;
    }
}