class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        //answer in list 4 num 
        // needed =target-(nums[i]-nums[j]-nums[k]);
        int n=nums.length;

        Set<List<Integer>> foursum=new HashSet<>();

        for(int i=0;i<n;i++){
            
            for(int j=i+1;j<n;j++){
                Set<Integer> set=new HashSet<>();

                
                

                for(int k=j+1;k<n;k++){
                    long needed=(long)target-nums[i]-nums[j]-nums[k];
                    if( needed>=Integer.MIN_VALUE &&
                         needed<=Integer.MAX_VALUE && 
                          set.contains((int)needed)) {

                        List<Integer> list=Arrays.asList((int)needed,nums[i],nums[j],nums[k]);
                        Collections.sort(list);
                        foursum.add(list);
                    }
                    set.add(nums[k]);
                }

            }
        }
        return new ArrayList<>(foursum);


        
    }
}