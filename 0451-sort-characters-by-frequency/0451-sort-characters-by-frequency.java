class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
       
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
         PriorityQueue<Character>max=new PriorityQueue<>((a,b)->map.get(b)-map.get(a));

         max.addAll(map.keySet());

         StringBuilder builder=new StringBuilder();
         
         while(!max.isEmpty()){
            char c=max.poll();
           int count=map.get(c);

            for(int i=0;i<count;i++){
                builder.append(c);

            }
         }
         return builder.toString();

    }
}