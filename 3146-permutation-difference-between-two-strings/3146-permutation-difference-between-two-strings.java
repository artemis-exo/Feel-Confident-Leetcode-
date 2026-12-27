// class Solution {
//     public int findPermutationDifference(String s, String t) {
//         int res=0;
//         for(int i=0; i<s.length();i++){
//             char ch=s.charAt(i);
//             int j=t.indexOf(ch);
//             res+=Math.abs(i-j);
//         }
//         return res;
//     }
// }

class Solution {
    public int findPermutationDifference(String s, String t) {
        int diff=0;
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0; i<s.length();i++){
            map.put(t.charAt(i),i);
        }
        for(int i=0; i<t.length();i++){
            int j=map.get(s.charAt(i));
            diff+=Math.abs(j-i);
        }
        return diff;
    }
}