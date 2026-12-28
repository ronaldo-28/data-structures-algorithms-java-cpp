class Solution {
public:
    string decryptMessage(string s) {
        stringstream ss(s);
        string chunk, res;
        while (ss >> chunk) {
            int p = chunk.find('#');
            string word = chunk.substr(0, p);
            int key = stoi(chunk.substr(p + 1)) % 26;
            for (char &c : word) c = 'a' + (c - 'a' - key + 26) % 26;
            if (!res.empty()) res += ' ';
            res += word;
        }
        return res;
    }
};