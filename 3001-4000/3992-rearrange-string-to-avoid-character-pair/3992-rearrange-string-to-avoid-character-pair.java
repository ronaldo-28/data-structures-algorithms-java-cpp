class Solution {
    public String rearrangeString(String s, char x, char y) {
        char[]arr= s.toCharArray();
        int a=0;
        int b=arr.length-1;
        while(a<b){
            while(a<b && arr[a]!=x){
                a++;
            }
                while(a<b && arr[b]!=y){
                    b--;
                }
            if(a<b){
            char temp=arr[a];
                arr[a]=arr[b];
                arr[b]=temp;
                a++;
                b--;
            }
            
        }
        return new String(arr);
    }
}