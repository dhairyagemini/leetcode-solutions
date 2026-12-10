class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<int[]>max= new PriorityQueue<>((a,b)->b[0]-a[0]);
        for(int i=0;i<score.length;i++){
            max.offer(new int[]{score[i],i});


        }
        String []ans=new String[score.length];
        int rank=1;

        while(!max.isEmpty()){
            int []cur=max.poll();
            int index=cur[1];

            if(rank==1)ans[index]="Gold Medal";
            else if(rank==2)ans[index]="Silver Medal";
            else if(rank==3)ans[index]="Bronze Medal";
            else ans[index]=String.valueOf(rank);
            rank++; 
        }
        return ans;
       
        
    }
}