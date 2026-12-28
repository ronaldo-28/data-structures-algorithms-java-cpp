class Solution {
    public boolean validDigit(int n, int x) {
        int org=n;
        int sum=0;
        while(org>0){
            int temp=org%10;
            sum++;
            org=org/10;
        }
        int pow=1;
        for(int i=1;i<sum;i++){
            pow=pow*10;
        }

        if(n/pow==x){
            return false;
        }

        while(n>0){
            int temp=n%10;
            if(temp==x){
                return true;
            }
            n=n/10;
        }

        return false;
    }
}