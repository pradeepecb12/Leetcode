class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String,Integer> output=new HashMap<>();

        HashMap<String,Integer> map=new HashMap<>();

        for(int i=0;i<list1.length;i++){
            map.put(list1[i],i);
        }
        int min=Integer.MAX_VALUE;

        for(int i=0;i<list2.length;i++){
            if(map.containsKey(list2[i])){
            
                min=Math.min(min,i+map.get(list2[i]));
                output.put(list2[i],i+map.get(list2[i]));
                


            }
           
        }

        List<String> res=new ArrayList<>();

        for(Map.Entry<String,Integer> entry:output.entrySet()){
            if(entry.getValue()==min){
                res.add(entry.getKey());
            }
        }
        String [] fine=new String[res.size()];

        for(int i=0;i<fine.length;i++){
            fine[i]=res.get(i);
        }
        return fine;
    }
}