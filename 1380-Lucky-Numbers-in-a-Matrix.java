class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
        for(int i = 0 ; i< m ; i++){
            for(int j = 0 ; j<n ;j++){
                int num = matrix[i][j];
                int min = matrix[i][0];
                for(int k = 0;k<n ; k++){
                        min = Math.min(min,matrix[i][k]);
                }
                int max = matrix[0][j];
                for(int k =0; k<m;k++){
                    max =Math.max(max,matrix[k][j]);
             
               }
               if( num == min && num == max){
                result.add(num);
               }
            }
        }
        return result;
        
    }
}