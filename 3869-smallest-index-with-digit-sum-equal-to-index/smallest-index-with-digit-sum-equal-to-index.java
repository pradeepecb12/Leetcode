class Solution {
    public int smallestIndex(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]==i && nums[i]<10 ){
                return i;
            }else if(nums[i]>9){
                int temp=0;
                int dump=nums[i];
                while(dump>0){
                    int digit=dump%10;
                    temp+=digit;
                    dump=dump/10;
                }
                if(temp==i){
                    return i;
                }

            }

        }
        return -1;
        
    }
}