class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;

        long sum=0;
        TreeSet<Integer> set=new TreeSet<>();
        for(int i=0;i<n;i++){
            
            set.clear();
            

            for(int j=i;j<n;j++){

                set.add(nums[j]);
                sum+=(long)set.last()-set.first();
            }
            

        }
        return sum;


        
    }
}