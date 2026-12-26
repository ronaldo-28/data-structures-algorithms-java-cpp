class Solution {
public:
    long long minimumCost(vector<int>& nums, long long k) {
        long long n = nums.size();
        long long r = k;
        long long count = 0;
        int mod = 1e9+7;

        for(int i = 0; i<n; i++)
        {
           count += nums[i];
        }

        count = max(0LL, count - k);
        long long ans = (count+k-1)/k;

        if(ans&1) return (((ans%mod)*(((ans+1)/2)%mod))%mod);
        else return ((((ans/2)%mod)*((ans+1)%mod))%mod);

        
    }
};