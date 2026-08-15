class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        boolean firstrow=false;
        boolean firstcol=false;

        //checking first row
        for(int i=0;i<n;i++){
            if(matrix[0][i]==0){
                firstrow=true;
                break;
            }
        }
        //checking first col
        for(int i=0;i<m;i++){
            if(matrix[i][0]==0){
                firstcol=true;
                break;
            }
        }

        // now first row and col act as a marker

        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][j]==0){
                    matrix[0][j]=0;
                    matrix[i][0]=0;
                }
            }
        }
        // set matrix to 0 with help of first row and col
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][0]==0 || matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }
        if(firstrow){
            for(int i=0;i<n;i++){
                matrix[0][i]=0;
            }
        }
        if(firstcol){
            for(int j=0;j<m;j++){
                matrix[j][0]=0;
            }
        }
    }
}