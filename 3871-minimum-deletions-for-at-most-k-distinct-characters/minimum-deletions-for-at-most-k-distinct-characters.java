class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        HashMap<Character,Integer> map =new HashMap <>();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        List<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());
        list.sort((a,b)-> Integer.compare(a.getValue(),b.getValue()));
        
        int count=0;
        int sum=0;
        int len=list.size();

        for(Map.Entry<Character,Integer>entry:list){
            if(len<=k){
                return sum;
            }else{
                sum+=entry.getValue();
                len--;
            }

            
            
        }
        return sum;


        
    }
}