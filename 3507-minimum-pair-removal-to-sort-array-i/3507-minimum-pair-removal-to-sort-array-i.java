class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Integer>arr=new ArrayList<>();
          for(int num:nums){
            arr.add(num);
          }
          int count=0;

        while(!isSorted(arr)){
            int min=Integer.MAX_VALUE;
            int index=0;
            for(int i=0;i<arr.size()-1;i++){
                int curr=arr.get(i)+arr.get(i+1);
                if(curr<min){
                    min=curr;
                    index=i;
                }
               
            }
             arr.set(index,min);
                arr.remove(index+1);
                count++;
            
        }
        return count;
        
    }

    private boolean isSorted(List<Integer>arr){
        for(int i=0;i<arr.size()-1;i++){
            if(arr.get(i)>arr.get(i+1))return false;
        }
        return true;
    }
}