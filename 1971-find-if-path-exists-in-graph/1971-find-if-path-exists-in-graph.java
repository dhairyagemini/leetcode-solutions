class Solution {
    List<List<Integer>>graph=new ArrayList<>();
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        boolean[] visit=new boolean[n];

        dfs(source,graph,visit);
        return visit[destination];
        }
    private void dfs(int node,List<List<Integer>>graph,boolean[] visit){
        visit[node]=true;
        

        for(int neigh:graph.get(node)){
            if(!visit[neigh]){
                dfs(neigh,graph,visit);
            }

        }
        
        

    }
}