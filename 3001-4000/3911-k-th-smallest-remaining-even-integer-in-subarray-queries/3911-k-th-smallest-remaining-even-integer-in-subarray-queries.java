class Solution {
    public int[] kthRemainingInteger(int[] nums, int[][] queries) {
        int no_nums = nums.length;
        int[] evenCounts = new int[no_nums+1];   // prefix sum on the number of even int found in nums
        int[] result = new int[queries.length];

        // populate prefix sum of even int in nums
        for (int i=1; i < no_nums+1; i++) {
            evenCounts[i] = evenCounts[i-1] + ((nums[i-1] & 1) == 0 ? 1 : 0);
        }

        // System.out.printf("[DEBUG]: evenCounts=%s %n", Arrays.toString(evenCounts));

        int i = 0;
        for (int[] query: queries) {
            int start0 = query[0];
            int end0 = query[1];
            int k = query[2];

            int lowerMark = (nums[start0] - 1) / 2;
            int upperMark = (nums[end0]) / 2;
            int no_remove = evenCounts[end0+1] - evenCounts[start0];

            // System.out.printf(" ".repeat(i));
            // System.out.printf("[DEBUG]: start0=%s, end0=%s, k=%s, lower=%s, upper=%s, no_remove=%s %n", start0, end0, k, lowerMark, upperMark, no_remove);

            // 1st segment
            if (k <= lowerMark) {
                result[i++] = 2 * k;
                continue;
            }

            // 3rd segment
            if (k + no_remove > upperMark) {
                result[i++] = 2 * (k + no_remove);
                continue;
            }

            // 2nd segment - binarySearch
            /*
                idea is to move UpperMark leftward till k + no_remove[start0...newUpperMark] hits 3rd segment.
                if k + no_remove[start0..middle] <= middleMark,  set end = middle -1  // still 2nd segment, move end leftward
                if k + no_remove[start0..middle] > middleMark,   set start = middle+1    // in 3rd segment

                find till start index cross end index ( start > end ), then start-1 is the right query that is equivalent to query[l,r,k]
                query[l,r,k] == query[l, start-1, k]

             */
            int start = start0;
            int end = end0;
            while (start <= end) {
                int middle = start + (end - start) / 2;   // middle is new position in query[start0, middle, k]
                int middleMark = nums[middle] / 2;          // position of nums[middle] in even sequence without any even removal
                int remove = evenCounts[middle+1] - evenCounts[start0];
                if (k + remove > middleMark) {
                    start = middle + 1;            // [start0, middleMark] already in 3rd segment, move start rightward
                } else {
                    end = middle - 1;              // [start0, middleMark] still in 2nd segment, move end leftward
                }
            }
            result[i++] = 2 * (k + evenCounts[start] - evenCounts[start0]);   // equivalent query is query[start0, start-1, k]

        }

        return result;
        
    }
}