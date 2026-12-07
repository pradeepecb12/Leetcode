class Solution {
    public boolean validPalindrome(String s) {
        int right=s.length()-1;
        int left=0;

        while(left<right){
            if(s.charAt(left)==s.charAt(right)){
                
            }else{
                return palindrome(s,left+1,right) || palindrome(s,left,right-1);
            }

            left++;
            right--;
        }
        return true;

        
    }
    public boolean palindrome(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;


    }
}