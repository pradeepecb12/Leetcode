class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max1=-1;
        int max2=-1;

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int temp=ch-'0';
                if(temp>max1){
                    max2=max1;
                    max1=temp;
                    
                }else if(temp>max2 && temp!=max1){
                    max2=temp;
                }
            }
        }
        return max2;
        
    }
}