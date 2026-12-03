class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max=0;
        int n=nums.length;
        double firstsum=0;

        for(int i=0;i<k;i++){
            firstsum+=nums[i];
        } 
        double maxsum=firstsum;
        for(int i=k;i<n;i++){
            firstsum+=nums[i]-nums[i-k];
            maxsum=Math.max(maxsum,firstsum);

        }

        double ams=maxsum/k;

        return ams;


        

        
    }
}