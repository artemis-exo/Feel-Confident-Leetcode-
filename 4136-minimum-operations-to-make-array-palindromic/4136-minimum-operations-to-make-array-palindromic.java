class DSU{
    int [] parent;
    int [] rank;
    Map<Integer,Integer>map;
    int nexId;

    public DSU(int n){
        parent=new int[n];
        rank=new int[n];
        map=new HashMap<>();
        nexId=0;
    }
    public int getid(int a){
        Integer id=map.get(a);
        if(id==null){
            id=nexId++;
            parent[id]=id;
            map.put(a,id);
        }
        return id;
    }
    public int find(int i){
       if(i==parent[i]){
        return i;
       }
       return parent[i]=find(parent[i]);
    }
    public boolean union(int a, int b){
        int root_A=find(getid(a));
        int root_B=find(getid(b));
        if(root_A==root_B){
            return false;
        }
        if(rank[root_A]<rank[root_B]){
            parent[root_A]=root_B;
        }
        else if(rank[root_A]>rank[root_B]){
            parent[root_B]=root_A;
        }
        else{
            parent[root_A]=root_B;
            rank[root_B]++;
        }
        return true;
    }
}
class Solution {
    public int minOperations(int[] nums) {
        DSU d=new DSU(nums.length);
        int ops=0;
        for(int i=0; i<nums.length/2; i++){
            if(nums[i]!=nums[nums.length-1-i] && d.union(nums[i],nums[nums.length-1-i])){
                ops++;
            }
        }
        return ops;
    }
}