class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(sb.length()>=1){
                int diff=Math.abs(sb.charAt(sb.length()-1)-ch);
                if(check(diff)){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
    public boolean check(int a ){
        return a==1 ||a==25;
    }
}