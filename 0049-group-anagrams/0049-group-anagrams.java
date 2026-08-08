class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map=new HashMap<>(); // HashMap created
        for(String str : strs) {
            int[] freq=new int[26]; // freq array to make key
            for(char c:str.toCharArray()) {
                freq[c-'a']++;
            }
            String key=Arrays.toString(freq); // Making string key
            if(!map.containsKey(key)) {
                map.put(key,new ArrayList<String>());
            }
            map.get(key).add(str);
        }
        return new ArrayList<>(map.values()); // Get only the values ignoring the keys
    }
}