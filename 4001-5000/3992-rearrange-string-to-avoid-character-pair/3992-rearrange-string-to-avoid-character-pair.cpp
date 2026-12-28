class Solution {
public:
    string rearrangeString(string s, char x, char y) {
        int n = s.size();

        int slow = 0;
        for (int fast = 0; fast < n; fast++) {
            if (s[fast] == y) {
                swap(s[slow], s[fast]);
                slow++;
            }
        }

        return s;
    }
};