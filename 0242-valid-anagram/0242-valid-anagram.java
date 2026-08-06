class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int j=0;j<t.length();j++) {
            char ch=t.charAt(j);
            int val=-1;
            if(map.containsKey(ch)){
                val=map.get(ch);
            }
            val--;
            if(val==0) map.remove(ch);
            else map.put(ch,val);
        }
        return map.size()==0;
    }
}