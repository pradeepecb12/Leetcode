class Solution {
    public String destCity(List<List<String>> paths) {
        String out=paths.get(0).get(1);

        HashMap<String ,String> map=new HashMap<>();
        for(int i=0;i<paths.size();i++){
            map.put(paths.get(i).get(0),paths.get(i).get(1));

        }
        
        while(map.containsKey(out)){
            out=map.get(out);
        }


       

        
        return out;
    }
}