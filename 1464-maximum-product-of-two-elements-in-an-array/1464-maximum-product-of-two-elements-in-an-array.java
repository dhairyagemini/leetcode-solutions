class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int sum=0;
        for(int i=1;i<nums.length;i++){
          int get1=nums[i-1]-1;
          int get2=nums[i]-1;
          sum=get1*get2;
        }
        return sum;
    }
}