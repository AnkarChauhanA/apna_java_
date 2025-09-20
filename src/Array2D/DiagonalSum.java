package Array2D;

public class DiagonalSum {
    public static void main(String[] args) {
        int[][] amtrix ={{1,2,3},{1,2,3},{1,2,3}};
        printDiagonalSum(amtrix);
    }
    public static int printDiagonalSum(int[][] num){
        int sum =0;
        for(int i=0; i<num.length; i++){
            for(int j=0; j<num[0].length; j++){
                if(i == j){
                    sum +=num[i][j];
                }else if(i+j == num.length){
                    sum +=num[i][j];
                }
            }
        }
        return sum;
    }
}
