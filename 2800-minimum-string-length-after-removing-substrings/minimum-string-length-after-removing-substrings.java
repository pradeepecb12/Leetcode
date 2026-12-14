class Solution {
    public int minLength(String s) {
        int n=s.length();

        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            sb.append(ch);
        }

        int count=0;

        boolean iruka=true;
        while(iruka){
            iruka=false;
            for(int i=0;i<sb.length()-1;i++){

                
                if( sb.charAt(i)=='A' && sb.charAt(i+1)=='B'){
                    sb.delete(i,i+2);
                    i--;
                    iruka=true;

                }else if(sb.charAt(i)=='C' && sb.charAt(i+1)=='D'){
                    sb.delete(i,i+2);
                    i--;
                    iruka=true;

                }
            }
        }
        
        return sb.length();

        
    }
}