class Solution {
    public String addSpaces(String s, int[] spaces) {
        HashSet<Integer> set=new HashSet<>();

        for(int num:spaces){
            set.add(num);
        }

        StringBuilder sb=new StringBuilder();

        for(int i=0;i<s.length();i++){
            if(set.contains(i)){
                sb.append(" ");
                sb.append(s.charAt(i));
            }else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
        
    }
}