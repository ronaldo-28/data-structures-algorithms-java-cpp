class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        for (String word : words) {
            if (!s.startsWith(word, idx)) {
                return false;
            }
            idx += word.length();
            if (idx == s.length()) {
                return true;
            }
        }
        return false;
    }
}