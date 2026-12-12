class Solution {
    public long maxProduct(int[] nums) {
        long largest=0, second=0;
        for(int i:nums){
            long x=Math.abs(i);
            if(x>largest){
                second=largest;
               largest=x;
            }
            else if(x>second){
                second=x;
            }
        }
        return largest*second*100000L;
    }
}