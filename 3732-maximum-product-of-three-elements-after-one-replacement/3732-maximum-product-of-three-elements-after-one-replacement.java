// Without sorting Optimal Approach
// class Solution {
//     public long maxProduct(int[] nums) {
//         long largest=0, second=0;
//         for(int i:nums){
//             long x=Math.abs(i);
//             if(x>largest){
//                 second=largest;
//                largest=x;
//             }
//             else if(x>second){
//                 second=x;
//             }
//         }
//         return largest*second*100000L;
//     }
// }

// With Sorting
class Solution {
    public long maxProduct(int[] nums) {
        // Comparator is not applcable in primitive int[]
        Integer [] arr=new Integer[nums.length];
        for(int i=0; i<nums.length; i++){
            arr[i]=nums[i];
        }
        Arrays.sort(arr,(a,b)->Math.abs(a)-Math.abs(b));
        return Math.abs((long)arr[arr.length-1])*Math.abs(arr[arr.length-2])*100000L;
    }
}