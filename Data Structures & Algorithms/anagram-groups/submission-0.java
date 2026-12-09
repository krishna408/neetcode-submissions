class Solution {

    private String getCountMap(String str){
        int[] cnt=new int[26];
        for(char c:str.toCharArray()){
            //char ch=(int)c-'a';
            cnt[c-'a']++;
        }
        return Arrays.toString(cnt);
    } 
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams=new HashMap<>();
        for(String each: strs){
            String key=getCountMap(each);
            if(!anagrams.containsKey(key)){
                anagrams.put(key, new ArrayList<>());
            }
            anagrams.get(key).add(each);
        }
        return new ArrayList<>(anagrams.values());
    }
}
