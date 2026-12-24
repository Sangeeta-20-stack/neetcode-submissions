class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String, List<String>> res = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] strChar=strs[i].toCharArray();
            Arrays.sort(strChar);
            String sortedStr = new String(strChar);
            
            if (!res.containsKey(sortedStr)) {
                res.put(sortedStr, new ArrayList<>());
            }
            res.get(sortedStr).add(strs[i]);
        }
        return new ArrayList<>(res.values());
    }
}
