package Array2D;

public class SpiralMatrix {
    public static void printSpiralMatrix(int[][] num){
        int startCol =0;
        int startRow =0;
        int endCol =num[0].length-1;
        int endRow=num.length-1;
        while(true){
            //top
            for(int j=startCol; j<=endCol; j++){
                System.out.print(num[startRow][j]+ " ");
            }
            //right
            for(int i=startRow+1; i<=endRow; i++){
                System.out.print(num[i][endCol] + " ");
            }
            //bottom boundry
            for(int j=endCol-1; j>=startCol; j--){
                if(startRow == endRow){
                    break;
                }
                System.out.print(num[endRow][j] + " ");
            }
            //left boundry
            for(int i=endRow-1; i>=startRow+1; i--){
                if(startCol == endCol){
                    break;
                }
                System.out.print(num[i][startCol] + " ");
            }
        System.out.println();
            startCol++;
            startRow++;
            endRow--;
            endCol--;
        }
    }
    public static void main(String[] args) {
        int[][] matrix={{1,2,3},

                {13,14,15}};
        printSpiralMatrix(matrix);
    }
}
