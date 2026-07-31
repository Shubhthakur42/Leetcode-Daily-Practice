class Solution {
    public int totalFruit(int[] fruits) {
        int n=fruits.length;
        int low=0, high=0;
        int res=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        while(high<n) {
            map.put(fruits[high],map.getOrDefault(fruits[high],0)+1);
            while(map.size()>2) {
                int freq=map.get(fruits[low]);
                freq--;
                if (freq == 0) {
                    map.remove(fruits[low]);
                } else {
                    map.put(fruits[low], freq);
                }
                low++;
            }
            res=Math.max(res,high-low+1);
            high++;
        }
        return res;
    }
}