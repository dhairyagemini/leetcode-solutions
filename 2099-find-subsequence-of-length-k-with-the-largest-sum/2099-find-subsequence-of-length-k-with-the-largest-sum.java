class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<int[]>max=new PriorityQueue<>((a,b)->b[0]-a[0]);
        int[]arr=new int[k];
        for(int i=0;i<nums.length;i++){
            max.offer(new int []{nums[i],i});
            }
            List<int[]>select=new ArrayList();
        for(int i=0;i<k;i++){
          select.add(max.poll());

            }
            select.sort((a,b)->a[1]-b[1]);
            for(int i=0;i<k;i++){
                arr[i]=select.get(i)[0];
            }

        
        return arr;

    }
}