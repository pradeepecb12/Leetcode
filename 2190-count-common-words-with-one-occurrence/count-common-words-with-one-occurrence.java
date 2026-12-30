class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<words1.length;i++){
            map.put(words1[i],map.getOrDefault(words1[i],0)+1);
        }
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<words2.length;i++){
            Integer count=map.get(words2[i]);
            if(count!=null && count == 1){
                map.put(words2[i],map.getOrDefault(words2[i],0)+1);
                set.add(words2[i]);
            }else if( count !=null ){
                if(count >1 ||  count <1){
                    map.put(words2[i],-1);
                    set.remove(words2[i]);

                }
                
            }
        }
        return set.size();

        
        
    }
}