class Solution {
    private static final int[] SUM_100=new int[100];
    static{
        for(int i=0;i<100;i++){
            SUM_100[i]=(i/10)+(i%10);
        }
    }
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        int start=d>1?d:1;
        if(start>=n){
            return 0L;
        }
        for(int i=0;i<n;i++){
            int x=nums[i];
            int sum=0;
            while(x>=100){
                int q=x/100;
                sum+=SUM_100[x-q*100];
                x=q;
            }
            nums[i]=sum+SUM_100[x];
        }
        int[] freq=new int[85];
        long pairs=0;
        for(int j=start;j<n;j++){
            freq[nums[j-start]]++;
            pairs+=freq[nums[j]];
        }
        return pairs;
    }
}