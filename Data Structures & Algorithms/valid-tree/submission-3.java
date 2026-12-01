class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(n == 0 || edges.length != n - 1){
            return false;
        }
        boolean visited[] = new boolean[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(); 
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int e[] : edges){
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }   
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                if(dfs(i , visited , adj , -1)){
                    return false;
                }
               }
            }
         // Check connectivity
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                return false;
            }
        }
            return true;
     }
     boolean dfs(int curr , boolean visited[] , ArrayList<ArrayList<Integer>> adj , int parent){
        visited[curr] = true;
        for(int e : adj.get(curr)){
            if(!visited[e]){
                if(dfs(e , visited , adj , curr)){
                    return true;
                }
            }
            else if(e != parent){
                return true;
            }
        }
        return false;
     }
}

