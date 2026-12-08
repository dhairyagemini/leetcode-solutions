class Solution {
    public int maxProduct(int[] nums) {
        PriorityQueue<Integer>maxHeap=new PriorityQueue<>(Collections.reverseOrder());
        int sum=0;
        for(int n:nums){
            maxHeap.offer(n);
            
        }
      int first = maxHeap.poll();
      int second=maxHeap.peek();
       sum=(first-1)*(second-1);
        
        

        return sum;
    }
}