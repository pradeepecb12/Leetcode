class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int []arr=new int[k];
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
    
        List<Map.Entry<Integer,Integer>> sorted=new ArrayList<>(map.entrySet()); // sort pandraku list ku mathurom
        
        sorted.sort((a,b)-> b.getValue() - a.getValue()); // list ah sort pandrom with frequency and higher order
        for(int i=0;i<k;i++){
            arr[i]=sorted.get(i).getKey();
        } 
        return arr;  
    }
}