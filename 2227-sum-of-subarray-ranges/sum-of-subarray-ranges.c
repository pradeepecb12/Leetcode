long long subArrayRanges(int* nums, int numsSize) {
    long sum=0;
    for(int i=0;i<numsSize;i++){
        int max=INT_MIN;
        int min=INT_MAX;
        for(int j=i;j<numsSize;j++){
            if(nums[j]>max){
                max=nums[j];
            }

            if(nums[j]<min){
                min=nums[j];
            }

            sum+=max-min;
        }
    }

    return sum;



    
}