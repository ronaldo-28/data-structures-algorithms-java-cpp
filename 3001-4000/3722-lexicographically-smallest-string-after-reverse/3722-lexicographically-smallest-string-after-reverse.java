class Solution {
    public String lexSmallest(String str) {
        if(str.length()==1) return str;
        char minChar = str.charAt(0);
        char maxChar = str.charAt(0);
        int minIndex = 0;
        int maxIndex = 0;
        String ans= "";
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) <=minChar){
                String result = "";
                minChar = str.charAt(i);
                minIndex = i;
                String reversedPart = new StringBuilder(str.substring(0, minIndex + 1)).reverse().toString();
                result = reversedPart + str.substring(minIndex + 1);
                if (ans.isEmpty() || result.compareTo(ans) < 0) {
                    ans = result;
                }
            }
            if (str.charAt(i) >= maxChar) {
                String result = "";
                maxChar = str.charAt(i);
                maxIndex = i;
                String reversedPart = new StringBuilder(str.substring(maxIndex)).reverse().toString();
                result = str.substring(0, maxIndex) + reversedPart;
                if (ans.isEmpty() || result.compareTo(ans) < 0) {
                    ans = result;
                }
            }
        }

        // String result = "";
        // if (minIndex == str.length() - 1&&minChar==str.charAt()) {
        //     String reversedPart = new StringBuilder(str.substring(1)).reverse().toString();
        //     result = str.substring(0, 1) + reversedPart;
        // }
        // else if (minIndex != 0) {
        //     String reversedPart = new StringBuilder(str.substring(0, minIndex + 1)).reverse().toString();
        //     result = reversedPart + str.substring(minIndex + 1);
        // }
        // else {
        //     String reversedPart = new StringBuilder(str.substring(maxIndex)).reverse().toString();
        //     result = str.substring(0, maxIndex) + reversedPart;
        // }
        return ans;
    }
}