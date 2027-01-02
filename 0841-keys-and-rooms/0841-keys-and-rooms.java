class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visit=new boolean[rooms.size()];
        dfs(0,rooms,visit);
        for(boolean visited:visit){
        if(!visited)return false;
        }
        return true;
        
    }
    private void dfs(int node,List<List<Integer>>rooms,boolean[] visit){
       visit[node]=true;
       
       for(int neigh:rooms.get(node)){
        if(!visit[neigh]){
            dfs(neigh,rooms,visit);
        }
       }

    }
}