// Problem: 898. Transpose Matrix
// Difficulty: Easy
// Language: Java
// Performance: 1 ms (53.7%), 46.5 MB (12.7%)
// Submitted: 2026-12-23T09:38:44.466Z

class Solution {
    public int[][] transpose(int[][] matrix) {
        int row=matrix.length;
        int col=matrix[0].length;
        int [][] result=new int[col][row];
        for(int i =0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                result[j][i]= matrix[i][j];
            }
        }return result;
    }
}