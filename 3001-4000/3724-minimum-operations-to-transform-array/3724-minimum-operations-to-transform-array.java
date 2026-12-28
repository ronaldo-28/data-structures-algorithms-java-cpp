class Solution {
    public long minOperations(int[] nums1, int[] nums2) {
        long re = 0;
        int costLast = Integer.MAX_VALUE;
        int last = nums2[nums1.length];
        for(int i = 0; i < nums1.length; i++){
            int a = Integer.min(nums1[i], nums2[i]);
            int b = nums1[i] + nums2[i] - a;
            re += b - a;
            if(costLast == 0){
                continue;
            }
            if(a <= last && last <= b){
                costLast = 0;
            }else if(b < last){
                costLast = Integer.min(costLast, last - b);
            }else{
                costLast = Integer.min(costLast, a - last);
            }
            
        }
        return re + costLast + 1;
    }

    record P(int from, int to){}
}