class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0; i<s.length();i++){
            char c= s.charAt(i);
            if(Character.isDigit(c)){
                char d=s.charAt(i-1);
                 c=(char)((int)d+(c-'0'));
            }
            sb.append(c);
        }
        return sb.toString();
        
    }
}