class Solution {
    private static final int MOD = 1000000007;
    private static final int MAX_NUM = 5000;
    private static final int MAX_SUM = 50;
    private static final int[] digitSumCache = new int[MAX_NUM + 1];
    private static final int[][] precomputedNumbers = new int[MAX_SUM + 1][];

    static {
        // Precompute digit sums for 0 to 5000 using direct formula
        for (int num = 0; num <= MAX_NUM; num++) {
            int thousands = num / 1000;
            int hundreds = (num % 1000) / 100;
            int tens = (num % 100) / 10;
            int units = num % 10;
            digitSumCache[num] = thousands + hundreds + tens + units;
        }

        // Precompute numbers for each sum from 0 to MAX_SUM
        List<List<Integer>> numbersBySum = new ArrayList<>(MAX_SUM + 1);
        for (int s = 0; s <= MAX_SUM; s++) {
            numbersBySum.add(new ArrayList<>());
        }
        for (int num = 0; num <= MAX_NUM; num++) {
            int s = digitSumCache[num];
            if (s <= MAX_SUM) {
                numbersBySum.get(s).add(num);
            }
        }

        // Convert lists to sorted arrays
        for (int s = 0; s <= MAX_SUM; s++) {
            List<Integer> list = numbersBySum.get(s);
            int[] arr = new int[list.size()];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = list.get(i);
            }
            Arrays.sort(arr);
            precomputedNumbers[s] = arr;
        }
    }

    public int countArrays(int[] digitSum) {
        int n = digitSum.length;
        int[][] lists = new int[n][];
        for (int i = 0; i < n; i++) {
            int s = digitSum[i];
            if (s < 0 || s > MAX_SUM) {
                return 0;
            }
            int[] nums = precomputedNumbers[s];
            if (nums.length == 0) {
                return 0;
            }
            lists[i] = nums;
        }

        // Initialize DP for the first position
        int[] prevDp = new int[lists[0].length];
        Arrays.fill(prevDp, 1);

        for (int i = 1; i < n; i++) {
            int[] currentList = lists[i];
            int[] prevList = lists[i - 1];
            int[] currentDp = new int[currentList.length];
            int j = 0;
            int currentSum = 0;

            for (int k = 0; k < currentList.length; k++) {
                int x = currentList[k];
                while (j < prevList.length && prevList[j] <= x) {
                    currentSum = (currentSum + prevDp[j]) % MOD;
                    j++;
                }
                currentDp[k] = currentSum;
            }

            // Check if all currentDp are zero
            boolean allZero = true;
            for (int val : currentDp) {
                if (val != 0) {
                    allZero = false;
                    break;
                }
            }
            if (allZero) {
                return 0;
            }

            prevDp = currentDp;
        }

        int result = 0;
        for (int val : prevDp) {
            result = (result + val) % MOD;
        }
        return result;
    }
}