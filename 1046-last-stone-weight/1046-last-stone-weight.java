class Solution {
    public int lastStoneWeight(int[] stones) {
            PriorityQueue<Integer>max=new PriorityQueue<>(Collections.reverseOrder()); 

            for(int n:stones){
                max.offer(n);
            }
            while(max.size()>1){
                int first=max.poll();
                int second=max.poll();
                
                    if(first!=second){
                        int n=first-second;
                        max.offer(n);
                    }
                }
            
         return (max.isEmpty())?0:max.peek();

    }
}