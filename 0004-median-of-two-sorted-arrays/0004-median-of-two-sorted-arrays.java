class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int i=0, j=0, k=0;
        ArrayList<Integer> arr = new ArrayList<>();
        while(i<n1 && j<n2) {
            if(nums1[i]>nums2[j]) {
                arr.add(nums2[j]);
                j++;
            }
            else{
                arr.add(nums1[i]);
                i++;
            }
        }
        while(i<n1) {
            arr.add(nums1[i]);
            i++;
        }
        while(j<n2) {
            arr.add(nums2[j]);
            j++;
        }
        
        int size=arr.size();
        int mid=size/2;
        if(size%2!=0) {
            return (double) arr.get(mid);
        }
        return (double) (arr.get(mid-1)+arr.get(mid))/2;
    }
}