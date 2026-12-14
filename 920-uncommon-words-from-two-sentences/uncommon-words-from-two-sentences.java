class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String [] words=s1.split(" ");
        HashMap<String,Integer> check=new HashMap<>();

        for(int i=0;i<words.length;i++){
            check.put(words[i],check.getOrDefault(words[i],0)+1);
        }


        String [] sen=s2.split(" ");

        for(int i=0;i<sen.length;i++){
            check.put(sen[i],check.getOrDefault(sen[i],0)+1);

        }
        List<String> contains=new ArrayList<>();


        for(Map.Entry<String,Integer> entry:check.entrySet()){
            if(entry.getValue()==1){
                contains.add(entry.getKey());
            }
        }

        String [] res=new String[contains.size()];
        int j=0;
        for(int i=0;i<contains.size();i++){
            res[j++]=contains.get(i);
        }

        return res;



        
    }
}