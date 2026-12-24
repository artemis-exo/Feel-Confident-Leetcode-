class Solution {
    public int bulbSwitch(int n) {
        int cos=0;
        for(int i=1; i<=n;i++){
            if(i*i>n){
                break;
            }
            if(i*i<=n){
                cos++;
            }
        }
        return cos;
    }
}