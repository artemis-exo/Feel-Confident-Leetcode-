class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0;
        for(int i:nums){
            sum+=i;
        }
        long min=Long.MAX_VALUE;
        long pref=0;
        int res=0;
        for(int i=0; i<nums.length; i++){
           pref+=nums[i];
           long suff=sum-pref;
           long avg1=pref/(i+1);
           long avg2=(i==nums.length-1)?0:suff/(nums.length-i-1);
           if(Math.abs(avg1-avg2)<min){
               res=i;
               min=Math.abs(avg1-avg2);
           }
        }
        return res;
    }
}