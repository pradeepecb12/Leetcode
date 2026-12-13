class Solution {
    public int countPartitions(int[] nums) {
        int n=nums.length;
        int sum=0;
        int count=0;


        for(int x:nums){
            sum+=x;
        }


        int div=0;

        for(int i=0;i<n-1;i++){

            div+=nums[i];
            sum-=nums[i];

            int temp = div-sum;

            if(temp %2  == 0){
                count++;

            }

            


        }
        return count;
        
    }
}