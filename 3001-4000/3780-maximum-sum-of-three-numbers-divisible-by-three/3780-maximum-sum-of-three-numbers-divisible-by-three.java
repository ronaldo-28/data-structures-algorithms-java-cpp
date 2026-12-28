class Solution {
    public int maximumSum(int[] nums) {
        int[][] arr = new int[3][3];

        for ( int num : nums ) {
            int[] sub = arr[num % 3];
            if ( sub[1] < num ) {
                if ( sub[0] < num ) {
                    sub[2] = sub[1]; sub[1] = sub[0]; sub[0] = num;
                } else {
                    sub[2] = sub[1]; sub[1] = num;
                }
            } else {
                if ( sub[2] < num ) sub[2] = num;
            }
        }
// System.out.println(Arrays.toString(arr[0]));
// System.out.println(Arrays.toString(arr[1]));
// System.out.println(Arrays.toString(arr[2]));
        int result = 0;
        if ( arr[0][2] > 0 )
            result = Math.max(result, arr[0][0]+arr[0][1]+arr[0][2]);
        if ( arr[1][2] > 0 )
            result = Math.max(result, arr[1][0]+arr[1][1]+arr[1][2]);
        if ( arr[2][2] > 0 )
            result = Math.max(result, arr[2][0]+arr[2][1]+arr[2][2]);
        if ( arr[0][0] > 0 && arr[1][0] > 0 && arr[2][0] > 0 )
            result = Math.max(result, arr[0][0]+arr[1][0]+arr[2][0]);

        return result;
    }
}