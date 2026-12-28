class Solution {
    public int countSubarrays(int[] A) {
        Set<Integer> s = new HashSet<>();
        for (int a : A) {
            s.add(a);
        }
        return A.length - s.size();
    }
}