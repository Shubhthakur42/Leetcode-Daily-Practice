class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int[][] arr=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=matrix[j][i];
            }
        }
        for(int i=0;i<n;i++){
            int l=0;
            int high=n-1;
            while(l<high){
                int temp=arr[i][l];
                arr[i][l]=arr[i][high];
                arr[i][high]=temp;
                l++;
                high--;
            }
            l=0;
            high=n-1;
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                matrix[i][j]=arr[i][j];
            }
        }
    }
}