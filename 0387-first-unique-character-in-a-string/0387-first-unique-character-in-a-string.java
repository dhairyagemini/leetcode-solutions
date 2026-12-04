class Solution {
    public int firstUniqChar(String s) {
        Queue<Character>q=new LinkedList<>();
        HashMap<Character,Integer>map=new HashMap<>();
        for(char w:s.toCharArray()){
               map.put(w,map.getOrDefault(w,0)+1);
                 q.offer(w);

        }
       for(int i=0;i<s.length();i++){
        if(map.get(s.charAt(i))==1){
            return i;
        }
        
       }

       

        
      return -1;  
    }
}