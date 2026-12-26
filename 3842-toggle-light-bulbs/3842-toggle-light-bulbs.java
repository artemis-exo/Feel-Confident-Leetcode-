class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> li=new ArrayList<>();
        int [] cnt=new int[101];
        for(int i=0; i<bulbs.size();i++){
             cnt[bulbs.get(i)]++;
        }
        for(int i=1;i<cnt.length;i++){
            if(cnt[i]%2==1){
                li.add(i);
            }
        }
        return li;
    }
}