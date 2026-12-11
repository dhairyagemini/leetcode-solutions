class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]>min=new PriorityQueue<>((a,b)->((a[0]*a[0]+a[1]*a[1])-(b[0]*b[0]+b[1]*b[1])));
 int [][]m=new int[k][2];
        for(int[]n:points){
            min.offer(n);
        }
           for(int i=0;i<k;i++){
            m[i]=min.poll();
           }
             
        
        return m;
    }
}