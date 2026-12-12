class Solution {
    public int fillCups(int[] amount) {
        PriorityQueue<Integer>maxHeap=new PriorityQueue<>(Collections.reverseOrder());

        int total=0;
        int max=0;
    
        for(int sum:amount){
           maxHeap.offer(sum);
           int maximum=maxHeap.peek();
           total+=sum;
           int num=(total+1)/2;
           max=Math.max(num,maximum);
        }

        return max;

    }
}