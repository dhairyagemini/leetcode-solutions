     class Solution {
                            public int leastInterval(char[] tasks, int n) {
                                HashMap<Character,Integer>map=new HashMap<>();
                                PriorityQueue<Integer>max=new PriorityQueue<>(Collections.reverseOrder());
                                for(char task:tasks){
                                    map.put(task,map.getOrDefault(task,0)+1);
                                }
                                for(int freq:map.values()){
                                    max.offer(freq);
                                }
                                int time=0;
                                while(!max.isEmpty()){
                                    List<Integer>temp=new ArrayList<>();
                                    int cycle=n+1;
                                    while(cycle>0&&!max.isEmpty()){
                                        int freq=max.poll();
                                    if(freq>1){
                                        temp.add(freq-1);
                                    }
                                    time++;
                                    cycle--;}

                                    for(int rem:temp){
                                        max.offer(rem);
                                    }
                                    if(max.isEmpty()) break;

                                    
                                    time+=cycle;
                                }
                            return time;
             }
                        }