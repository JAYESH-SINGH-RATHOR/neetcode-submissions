 // using dfs Solution 

// class Solution {
//     public int countComponents(int n, int[][] edges) {
//        boolean visited[] = new boolean[n];
//        int count = 0;
//         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
//        for(int i = 0; i < n; i++){
//             adj.add(new ArrayList<>());
//        }
//        for(int e[] : edges){
//         int  u = e[0];
//         int v = e[1];
//         adj.get(u).add(v);
//         adj.get(v).add(u);
//        }
//        for(int i = 0; i < n; i++){
//         if(!visited[i]){
//             dfsUtil(i , adj , visited);
//             count++;
//         }
//        }
//        return count;
//     }
//     void dfsUtil(int curr , ArrayList<ArrayList<Integer>> adj , boolean visited[]){
//         visited[curr] = true;
//         for(int e : adj.get(curr)){
//             if(!visited[e]){
//                 dfsUtil(e , adj , visited);
//             }
//         }
//     }
// }


class Solution {
    public int countComponents(int n, int[][] edges) {
      boolean visited[] = new boolean[n];
      int count = 0;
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
      Queue<Integer> q = new LinkedList<>();
      for(int i = 0; i < n; i++){
        if(!visited[i]){
            visited[i] = true;
            q.add(i);
            count++;
            while(!q.isEmpty()){
                int curr = q.remove();
                for(int e : adj.get(curr)){
                    if(!visited[e]){
                        visited[e] = true;
                        q.add(e);
                    }
                }
            }
        }
      }
      return count;
    }
}