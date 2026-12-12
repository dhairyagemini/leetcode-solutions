class Solution {
    public int fillCups(int[] amount) {
       
        int total=0;
        int max=0;
        int maximum=0;
    
        for(int sum:amount){
           
           
           total+=sum;
          
           max=Math.max(max,sum);

        }

        return maximum=Math.max(max,(total+1)/2);

    }
}