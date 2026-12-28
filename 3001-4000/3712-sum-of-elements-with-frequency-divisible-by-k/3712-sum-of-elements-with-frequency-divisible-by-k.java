class Solution {
    public int sumDivisibleByK(int[] a, int k) {
        int n=a.length;
        int f[]=new int[101];
        for(int i=0;i<n;i++){
            f[a[i]]++;
        }
        int sum=0;
        for(int i=0;i<n;i++){
            if(f[a[i]]%k==0){
                sum+=a[i];
            }
        }
        return sum;
    }
}