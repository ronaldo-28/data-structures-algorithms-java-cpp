=class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];
        for (char[] mapping : mappings) {
            allowed[mapping[0]][mapping[1]] = true;
        }

        char[] text = s.toCharArray();
        char[] pattern = sub.toCharArray();
        window:
        for (int start = 0; start + pattern.length <= text.length; start++) {
            for (int i = 0; i < pattern.length; i++) {
                char original = pattern[i];
                char actual = text[start + i];
                if (original != actual && !allowed[original][actual]) {
                    continue window;
                }
            }
            return true;
        }
        return false;
    }
}