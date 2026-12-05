class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        Queue<Integer>q=new LinkedList<>();
          int n=deck.length;
          int []ans=new int[n];
          for(int i=0;i<n;i++){
            q.offer(i);
          }
          for(int card:deck){
            int result=q.poll();
            ans[result]=card;

          
          if(!q.isEmpty()){
            q.offer(q.poll());
          }
          }
          return ans;
    }
}