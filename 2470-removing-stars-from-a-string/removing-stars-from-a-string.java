class Solution {
    public String removeStars(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            sb.append(ch);
        }

        int n=s.length();

        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='*'){
                sb.deleteCharAt(i);
                sb.deleteCharAt(i-1);
                i-=2;


            }
        }


        return sb.toString();
        
    }
}