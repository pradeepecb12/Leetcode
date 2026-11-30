class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int sum=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]>9){
                int max=Integer.MIN_VALUE;
                int temp=nums[i];
                int k=0;

                while(temp>0){
                    int digit=temp%10;
                    max=Math.max(max,digit);
                    temp=temp/10; 
                    k++;
                }
                String number="";
                for(int j=1;j<=k;j++){
                    number+=max;
                }
                sum+=Integer.parseInt(number);

            }else{
                sum+=nums[i];
            }
        }
        return sum;
        
    }
}