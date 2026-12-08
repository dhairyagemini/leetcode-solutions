class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer>max=new PriorityQueue<>(Collections.reverseOrder());
        
        
       
        for(int n:nums){
            max.offer(n);
        }
        for(int i=1;i<k;i++){
            max.poll();
        }
     
            
        
        
        return max.peek(); 
    }
}