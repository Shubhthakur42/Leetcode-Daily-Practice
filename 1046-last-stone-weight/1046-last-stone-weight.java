class Solution {
    public int lastStoneWeight(int[] stones) {
        int n=stones.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int x:stones) {
            pq.add(x);
        }
        while(pq.size()>1){
            int y=pq.remove();
            int x=pq.remove();
            if(x!=y) {
                y=y-x;
                pq.add(y);
            }
        }
        if(pq.size()==0) return 0;
        return pq.peek();
    }
}