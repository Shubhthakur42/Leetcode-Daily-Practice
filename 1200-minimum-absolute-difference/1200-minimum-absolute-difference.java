class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        int n=arr.length;
        Arrays.sort(arr);
        List<List<Integer>> ans=new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        int minGap=Integer.MAX_VALUE;
        for(int i=0;i<n-1;i++){
            int gap=Math.abs(arr[i]-arr[i+1]);
            if(gap<=minGap){
                if(gap<minGap) ans.clear();
                minGap=gap;
                temp.add(arr[i]);
                temp.add(arr[i+1]);
                ans.add(new ArrayList<>(temp));
                temp.clear();
            }
            
        }
        return ans;
    }
}