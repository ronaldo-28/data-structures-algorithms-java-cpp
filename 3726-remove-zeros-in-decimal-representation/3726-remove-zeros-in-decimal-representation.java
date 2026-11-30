class Solution {
    public long removeZeros(long n) {
        long s=0;
        long place=1;
        while(n!=0){
            long digit= n%10;
            if (digit!=0){
                s=digit*place+s;
                place=place*10;
            }
            n=n/10;
        }
        return s;
    }
}