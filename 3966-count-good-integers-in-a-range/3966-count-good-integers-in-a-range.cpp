class Solution {
public:
    vector<vector<vector<long long>>>dp;
    long long get(string &s,int n,int i,int prev,bool small,int k){
        if(i==n)return 1;
        if(dp[i][prev][small]!=-1)return dp[i][prev][small];
        long long res=0;
        int start= max((int)0, prev-k);
        int end= min((int)9, prev+k);
        if(small==false)end= min(end,(int)(s[i]-'0'));
        
        for(int j=start;j<=end;j++){
            res+= get(s,n,i+1,j,small or (j< (s[i]-'0') ),k);
        }
        return dp[i][prev][small]=res;
    }
    long long f(long long num,long long k){
        dp.assign(16,vector<vector<long long>>(10,vector<long long>(2,-1)));

        string s= to_string(num);
        int n=s.size();
        long long res=0;
        for(int len=0;len<n;len++){
            int mx= (len==0?s[0]-'0':9);
            for(int prev=1;prev<=mx;prev++){
                if(len==0 and prev==mx){
                    res += get(s,n,len+1,prev,false,k);
                }
                else{
                    res += get(s,n,len+1,prev,true,k);
                }
            }
        }
        return res;
    }
    long long goodIntegers(long long l, long long r, int k) {
        return f(r,k)-f(l-1,k);
    }
};