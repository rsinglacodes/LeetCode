class Solution {
    public void setZeroes(int[][] matrix) {
        HashSet<Integer> a=new HashSet<>();
        HashSet<Integer> b = new HashSet<>();

        int m=matrix.length;
        int n = matrix[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j] ==0){
                    a.add(i);
                    b.add(j);
                }
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(a.contains(i)){
                    matrix[i][j]=0;
                }
                if(b.contains(j)){
                    matrix[i][j]=0;
                }
            }
        }         
        
    }
}