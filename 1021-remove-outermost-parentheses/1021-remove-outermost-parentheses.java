class Solution {
    public String removeOuterParentheses(String s) {
        
         StringBuilder result=new StringBuilder();
        int dept=0;
        for(char c:s.toCharArray()){
            if(c=='('){
            if(dept>0){
                result.append(c);
            }
            dept++;
            }
            else{
                dept--;
                if(dept>0){
                    result.append(c);

                }
            }
        }
       
        
         return result.toString();
    }
   
}