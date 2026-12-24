class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>(); 
        int low=0;
        int high=0;
        int res=0;
        int maxFreq=0;
        for(high=0;high<s.length();high++){
            char ch=s.charAt(high);
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxFreq=Math.max(maxFreq,map.get(ch));
            while((high-low+1)-maxFreq>k){
                char ch2=s.charAt(low);
                map.put(ch2,map.get(ch2)-1);
                if(map.get(ch2)==0){
                    map.remove(ch2);
                }
                low++;
            }
            res=Math.max(high-low+1,res);
        }  
        return res;
    }
}
