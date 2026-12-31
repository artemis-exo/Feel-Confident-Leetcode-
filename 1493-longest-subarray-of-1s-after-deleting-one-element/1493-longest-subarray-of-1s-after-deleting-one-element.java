class Solution {
    public int longestSubarray(int[] nums) {
        int j=0,i=0;
        int max=0,cnt=0;
        while(j<nums.length){
            cnt+=nums[j]==0?1:0;

             // Shrink the window until the count of zero's
            // is less than or equal to 1.
            while(cnt>1){
            cnt-=nums[i]==0?1:0;
            i++;
            }
            max=Math.max(max,j-i);
            j++;
        }
        return max;
    }
}