class Solution {
    public int minOperations(String s) {
        int l = s.length();
        if(l <= 2){
            return l == 1 ? 0 : s.charAt(0) <= s.charAt(1) ? 0 : -1;
        }
        boolean sorted = true;
        for(int i = 1; i < l; i++){
            if(s.charAt(i-1) > s.charAt(i)){
                sorted = false;
                break;
            }
        }
        if(sorted){
            return 0;
        }
        boolean three = true;
        char first = s.charAt(0);
        for(int i = 1; i < l; i++){
            if(s.charAt(i) >= first){
                three = false;
                break;
            }
        }
        char last = s.charAt(l-1);
        if(three){
            for(int i = 0; i < l-1; i++){
                if(s.charAt(i) <= last){
                    three = false;
                    break;
                }
            }
            if(three){
                return 3;
            }
        }
        boolean one = true;
        for(int i = 1; i < l; i++){
            if(s.charAt(i) < first){
                one = false;
                break;
            }
        }
        if(one){
            return 1;
        }
        one = true;
        for(int i = 0; i < l-1; i++){
            if(s.charAt(i) > last){
                one = false;
                break;
            }
        }
        if(one){
            return 1;
        }
        return 2;
    }
}