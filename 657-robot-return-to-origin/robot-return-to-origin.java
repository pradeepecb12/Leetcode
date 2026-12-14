class Solution {
    public boolean judgeCircle(String moves) {
        int n=moves.length();
        int R=0,U=0;
        for(char ch:moves.toCharArray()){
            if(ch=='L'){
                R--;

            }else if(ch=='R'){
                R++;
                
            }else if(ch=='U'){
                U++;
            }else{
                U--;
            }
        }

        if(R!=0 || U!=0){
            return false;
        }
        return true;
        
    }
}