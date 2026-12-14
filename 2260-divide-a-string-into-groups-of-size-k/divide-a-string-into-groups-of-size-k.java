class Solution {
    public String[] divideString(String s, int k, char fill) {
        int split=s.length()/k;
        int n=s.length();
        int remain=(n+k-1)/k;
        

        String [] result=new String[remain];

        int j=0;
        String temp="";
        for(int i=0;i<s.length();i++){
            temp+=s.charAt(i);
            if(temp.length()==k){
                result[j++]=temp;
                temp="";
            }
        }
        while(!temp.isEmpty() && temp.length()<k){
            temp+=fill;
        }
        if(!temp.isEmpty()){
            result[j++]=temp;
        }
      
       
        

        return result;
    }
}