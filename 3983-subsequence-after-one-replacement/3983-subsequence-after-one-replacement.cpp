class Solution {
public:
    bool canMakeSubsequence(string s, string t) {
        int n = s.size();
        if( n > t.size() )
            return false;
        // Not modify char in string s, prefix s[ 0 : j0-1] is current prefix subsequence of t
        int j0 = 0;
        // modify ONLY once char in string s, prefix s[ 0 : j1-1] is current prefix subsequence of t
        int j1 = 0;
        for(auto &ch:t){
            // j1 generally matching
            if( s[j1] == ch )
                j1++;
            // to modify s[j0] to ch to force matching
            j1 = max( j1, j0 + 1);
            // j0 generally matching
            if( s[j0] == ch )
                j0++;
            if( j1 == n )
                return true;
        }
        return false;
    }
};