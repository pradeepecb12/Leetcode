class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        HashMap<String,Integer> map=new HashMap<>();

        int n=responses.size();
        for(int i=0;i<n;i++){

            HashSet<String> set=new HashSet<>();

            for(int j=0;j<responses.get(i).size();j++){
                set.add(responses.get(i).get(j));

            }



            for(String temp:set){
                map.put(temp,map.getOrDefault(temp,0)+1);
                
            }
            set.clear();

            
        }
        int max=Integer.MIN_VALUE;

        for(Map.Entry<String,Integer> entry:map.entrySet()){
            max=Math.max(entry.getValue(),max);

        }




       List<String> list=new ArrayList<>();
       for(Map.Entry<String,Integer> entry:map.entrySet()){
        if(entry.getValue()==max){
            list.add(entry.getKey());
        }
       }
       String [] arr=new String[list.size()];
       int plus=0;
       for(String temp:list){
        arr[plus++]=temp;
       }
       Arrays.sort(arr);

       
       return arr[0];
        

        

       

        
        
    }
}