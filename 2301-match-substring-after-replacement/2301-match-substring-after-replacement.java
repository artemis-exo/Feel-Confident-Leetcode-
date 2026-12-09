class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] check=new boolean[128][128];
        for(char [] ch:mappings){
            check[ch[0]][ch[1]]=true;
        }
        int n=s.length();
        int m=sub.length();
        for(int i=0; i<=n-m;i++){
            boolean flag=true;
            for(int j=0; j<m;j++){
                char a=s.charAt(j+i);
                char b=sub.charAt(j);
                if(a!=b &&!check[b][a]){
                    flag=false;
                    break;
                }
            }
            if(flag){
                    return true;
            }
        }
        return false;
    }
}