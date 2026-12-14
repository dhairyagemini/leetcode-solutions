class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<int[]>max=new PriorityQueue<>((a,b)->{
            if(a[0]==b[0]){return a[1]-b[1];}
        
        return a[0]-b[0];});
        for(int i=0;i<mat.length;i++){
            int soliders=solider(mat[i]);
            max.offer( new int[]{soliders,i});
        }
        int []result=new int[k];
        for(int i=0;i<k;i++){
            result[i]=max.poll()[1];
        }
        return result;

    }
    private int solider(int[] row){
        int left=0;
        int right=row.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(row[mid]==1)left=mid+1;
            else right=mid-1;
        }
        return left;
    }
}