// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         StringBuilder sb=new StringBuilder();
//         for(String i:words){
//             sb.append(i);
//             if(sb.toString().equals(s)){
//                 return true;
//             }
//         }
//         return false;
//     }
// }

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String full = "";
        for (String word : words) {
            full = full + word;

            if (full.equals(s)) {
                return true;
            }
            if (full.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}