class Solution {
    public int minimumBuckets(String hamsters) {
        int ops=0;
        for(int i=0; i<hamsters.length();i++){
            if(hamsters.charAt(i)=='H'){
                 if(i<hamsters.length()-1 && hamsters.charAt(i+1)=='.'){
                    ops++;
                    i+=2;
                }
                else if(i>0 && hamsters.charAt(i-1)=='.'){
                    ops++;
                }
                else{
                    return -1;
                }
            }
        }
        return ops;
    }
}