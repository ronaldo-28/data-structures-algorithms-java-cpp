class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        int arr[100]={0};
        vector<int> ans;
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            arr[bulbs[i]-1]++;
        }
        for(int i=0;i<100;i++){
            if(arr[i]%2!=0)
                ans.push_back(i+1);
        }
        sort(ans.begin(),ans.end());
        return ans;
    }
};