class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] cnt = new int[26];
        for (int i = 0; i < word.length(); i++) cnt[word.charAt(i) - 'a']++;
        int ans = 0;
        for (int i = 0; i < chars.length(); i++) {
            ans += Math.min(cnt[chars.charAt(i) - 'a'], limits[i]);
        }
        return ans;
    }
}