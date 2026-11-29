class DSU{
    int [] parent;
    int [] rank;

    DSU(int n){
        parent=new int[n];
        rank=new int[n];

        for(int i=0; i<n; i++){
            parent[i]=i;
        }
    }
    int find(int i){
        if(i==parent[i])
        return i;
        return parent[i]=find(parent[i]);
    }

    void union(int x, int y){
        int x_Par=find(x);
        int y_Par=find(y);
        if(x_Par==y_Par){
            return;
        }
        if(rank[x_Par]>rank[y_Par]){
            parent[y_Par]=x_Par;
        }
         else if(rank[y_Par]>rank[x_Par]){
            parent[x_Par]=y_Par;
        }
        else{
            parent[x_Par]=y_Par;
            rank[y_Par]++;
        }
    }
}

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu=new DSU(n);
        boolean [] result=new boolean[requests.length];
        for(int i=0; i<requests.length; i++){
            int u=requests[i][0];
            int v=requests[i][1];

            int rootU=dsu.find(u);
            int rootV=dsu.find(v);

            boolean flag=true;

            // if they are in different groups
            if(rootU!=rootV){
                for(int []it:restrictions){
                    int rootX=dsu.find(it[0]);
                    int rootY=dsu.find(it[1]);

                    if((rootX==rootU && rootY==rootV)||(rootX==rootV && rootY==rootU)){
                        flag=false;
                        break;
                    }
                }
            }
            if(flag){
                dsu.union(u,v);
            }
            result[i]=flag;
        }
        return result;
    }
}