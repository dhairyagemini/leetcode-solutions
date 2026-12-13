class Solution {
    public int largestInteger(int num) {
        String s=String.valueOf(num);

        PriorityQueue<Integer>even=new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer>odd = new PriorityQueue<>(Collections.reverseOrder());

         for(char c:s.toCharArray()){
            int digit =c-'0';
             
             if(digit%2==0)even.offer(digit);
             else odd.offer(digit);


         }
         int ans=0;
         for(char c:s.toCharArray()){
            int digit=c-'0';

            ans*=10;
            if(digit%2==0)ans+=even.poll();
            else ans+=odd.poll();
         }

         return ans;

    }
}