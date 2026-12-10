class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer>map=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }
        for(int it[]:operations){
            int a=it[0];
            int b=it[1];
            int idx=map.get(a);
            nums[idx]=b;
            map.remove(a);
            map.put(b,idx);
        }
        return nums;
    }
}