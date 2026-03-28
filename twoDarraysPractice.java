//1
// public class twoDarraysPractice{
//     public static void main(String args[]){
//         int matrix[][]={{4,7,8},{8,8,7}};
//         int count7 = 0;
//         for(int i =0;i<matrix.length;i++){
//             for(int j=0;j<matrix[0].length;j++){
//                 if(matrix[i][j]==7){
//                     count7++;
//                 }
//             }
            
//         }
//         System.out.print("count of 7 is :"+count7);
//     }
// }

//2
// public class twoDarraysPractice{
//     public static void main(String args[]){
//         int nums[][]={{1,4,9},{11,4,3},{2,2,3}};
//         int sum = 0;
//         for(int j=0;j<nums[0].length;j++){
//             sum += nums[1][j];
//         }
//         System.out.println("sum is:"+sum);
//     }
// }

//3
public class twoDarraysPractice{
    public static void printMatrix(int[][] matrix){
        System.out.println("the matrix is:");
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int row = 2, col = 3;
        int matrix[][]={{1,2,3},{4,5,6}};

        printMatrix(matrix);
        int transpose[][] = new int[col][row];
        for(int i=0;i<row;i++){
            for(int j = 0;j<col;j++){
                transpose[j][i] = matrix[i][j];
            }
        }
        printMatrix(transpose);  
    }
    
}
