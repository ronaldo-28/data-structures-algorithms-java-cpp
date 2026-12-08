class Solution {
    public int maximumAND(int[] nums, int k, int m) {
        // Arrays.sort(nums);
        return solve(nums, k, m);
    }

    private int solve(int[] nums, int k, int m) {
        boolean letgo = false;
        int res = 0;
        for (int b = 31; b >= 0; b--) {
            // if (letgo) {
                for (int i = 0; i < nums.length; i++) {
                    nums[i] = (int)(nums[i] & ((1L<<(b+1))-1));
                }
                Arrays.sort(nums);
            // }

            // if (b <= 6) {
            //     System.out.println("at " + b + " ,numer is ");
            //     for (int i = 0; i < nums.length; i++) {
            //         System.out.print(nums[i] + " ");
            //     }
            //     System.out.println();
            // }
            
            int cnt = 0;
            int i = nums.length - 1;
            for (; i >= 0; i--) {
                if ((nums[i] & (1 << b)) > 0) {
                    cnt++;
                } else {
                    break;
                }
            }
            if (cnt < m) {
                // try use k
                long need = 0;
                for (int j = i; j >= 0 && cnt + i-j+1 <=m; j--) {
                    need += (1 << b) - nums[j];
                }
                if (need <= k) {
                    k -= need;
                    // System.out.println("use in "+b+ " of "+need+" ,left"+k);
                    for (int j = i; j >= 0 && cnt + i-j+1 <=m; j--) {
                        nums[j] = (1 << b);
                    }
                    res |= (1 << b);
                    nums = Arrays.copyOfRange(nums, nums.length - m, nums.length);
                    continue;
                } else {
                    // if (b < 10) System.out.println("give up bit "+b);
                    // give up this bit
                    // if (cnt > 0) {
                    //     letgo = true;
                    // }
                }
            } else {
                // System.out.println("enough for bit "+b + " " + cnt);
                res |= (1 << b);
                // shrink array
                nums = Arrays.copyOfRange(nums, nums.length - cnt, nums.length);
            }
            
        }
        return res;
    }
}



/*
[82,55,96,50,71,83,45,69,32]
[96,83,82,71,69,55,50,45,32]
[32,19,18,7,5]  -> [19,18,7,5,0] 
[19,18,16,16,0]  
[3,2,0,0] 5+3+8+8


0011
0010
0000
0000


64+16

100101
 11000

 10111

*/