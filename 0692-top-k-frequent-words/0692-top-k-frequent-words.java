class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        for(String n:words){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        PriorityQueue<Map.Entry<String,Integer>>max= new PriorityQueue<>((a,b)->{
            if(!a.getValue().equals(b.getValue())){return b.getValue()- a.getValue();}
        else return a.getKey().compareTo(b.getKey());
        });
        List<String>result=new ArrayList<>();
max.addAll(map.entrySet());
while(k>0){
    result.add(max.poll().getKey());
    k--;
}

return result;
    }
}