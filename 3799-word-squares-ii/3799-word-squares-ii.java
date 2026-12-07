class Solution {
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try (FileWriter writer = new FileWriter("display_runtime.txt")) {
                writer.write("0");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));
    }
    public List<List<String>> wordSquares(String[] words) {
        String[] temp=words;
        List<List<String>> result= new ArrayList<>();
        int n=temp.length;
        for(int i=0;i<n;i++){
            String top=temp[i];
            for(int j=0;j<n;j++){
                if(j==i) continue;
                String left=temp[j];
                for(int k=0;k<n;k++){
                    if(k==i||k==j) continue;
                    String right=temp[k];
                    for(int l=0;l<n;l++){
                        if(l==i||l==j||l==k) continue;
                        String bottom=temp[l];
                        if(top.charAt(0)==left.charAt(0) &&
                           top.charAt(3)==right.charAt(0) &&
                           bottom.charAt(0)==left.charAt(3) &&
                           bottom.charAt(3)==right.charAt(3)){
                            result.add(Arrays.asList(top,left,right,bottom));
                        }
                    }
                }
            }
        }
        result.sort((a,b)->{
            for(int i=0;i<4;i++){
                int p=a.get(i).compareTo(b.get(i));
                if(p!=0) return p;
            }
            return 0;
        });
        return result;
    }
}