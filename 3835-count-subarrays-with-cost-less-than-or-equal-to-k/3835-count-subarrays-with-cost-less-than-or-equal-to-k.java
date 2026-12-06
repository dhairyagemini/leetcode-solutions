class Solution {
    public long countSubarrays(int[] nums, long k) {
       Deque<Integer>minq=new ArrayDeque<>();
       Deque<Integer>maxq=new ArrayDeque<>();
       long ans= 0;
       int l=0;
       for(int i=0;i<nums.length;i++){

 while(!maxq.isEmpty()&&nums[maxq.peekLast()]<=nums[i]){
            maxq.pollLast();


        }

        while(!minq.isEmpty()&&
        nums[minq.peekLast()]>=nums[i]){
            minq.pollLast();
        
        }
      
        minq.offerLast(i);
        maxq.offerLast(i);
        while(l<i 
        &&(long)(nums[maxq.peekFirst()]-nums[minq.peekFirst()])*(i-l+1)>k){
            l++;
        
            if(!maxq.isEmpty()&&
             maxq.peekFirst()<l){
                maxq.pollFirst();
            }
            if(!minq.isEmpty()&&
            minq.peekFirst()<l){
                minq.pollFirst();
            }


        }
        ans+=i-l+1;
        


       }
       return ans;
    }
}