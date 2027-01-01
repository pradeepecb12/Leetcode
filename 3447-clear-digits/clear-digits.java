class Solution {
    public String clearDigits(String s) {
        
        Stack<Character> stack=new Stack<>();

        int i=0;
        while(i<s.length()){
            Character ch=s.charAt(i);
            if(!stack.isEmpty() && Character.isDigit(ch)){
                stack.pop();
            }else{
                stack.push(ch);
            }
            i++;
            

        }
        StringBuilder sb=new StringBuilder();
        for(char ch : stack){
            sb.append(ch);
        }

        

        
        return sb.toString();   
    }
}