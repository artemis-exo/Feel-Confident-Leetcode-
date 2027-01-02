class Solution {
    public int secondHighest(String s) {
        int largest=-1,second=-1;
        for(int i=0; i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int val=ch-'0';
                if(val>largest){
                    second=largest;
                    largest=val;
                }
                else if(val<largest && val>second){
                    second=val;
                }
            }
        }
        return second;
    }
}