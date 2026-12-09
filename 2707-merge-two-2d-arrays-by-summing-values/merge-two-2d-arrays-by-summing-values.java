class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        TreeMap<Integer,Integer> map=new TreeMap<>();

        for(int i=0;i<nums1.length;i++){
            map.put(nums1[i][0],nums1[i][1]);
        }

        for(int i=0;i<nums2.length;i++){
            if(map.containsKey(nums2[i][0])){
                int temp=nums2[i][1]+map.get(nums2[i][0]);
                map.put(nums2[i][0],temp);
            }else{
                map.put(nums2[i][0],nums2[i][1]);
            }
        }
        int [][] res=new int[map.size()][2];

        int put=0;
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            res[put][0]=entry.getKey();

            res[put][1]=entry.getValue();
            put++;
        }
        return res;
        
        
    }
}