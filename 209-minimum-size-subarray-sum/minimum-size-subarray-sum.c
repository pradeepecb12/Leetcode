int minSubArrayLen(int target, int* nums, int numsSize) {
    int sum=0;
    int left=0;
    int minLen=INT_MAX;
    for(int right=0;right<numsSize;right++){
        sum+=nums[right];
        while(sum>=target){
            int temp=right-left+1;
            if(minLen > temp){
                minLen=temp;
            }
            sum-=nums[left];
            left++;
        }
    }
    return minLen!=INT_MAX ? minLen:0;
    
}