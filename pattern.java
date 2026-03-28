// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 for (int i=1; i<=4; i++){
//                         System.out.println("****");
//                 }
//         }
// }


//hollo rectangle//
// public class Pattern{
//     public static void hollo_rectangle(int totRows, int totCols){
//         for(int i=1;i<=totRows;i++){
//             for(int j=1;j<=totCols;j++){
//                 if(i ==1 || i == totRows || j ==1 || j == totCols){
//                     System.out.print("*");
//                 }else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }    
//     }
//     public static void main(String args[]){
//         hollo_rectangle(4,5);
//     }
// }


//inverted half pyramid//
// public class pattern{
//     public static void inverted_half_pyramid( int n ){
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" ");
//             }
//             for(int j=1; j<=i; j++) {
//             System.out.print("*");
//         }
//         System.out.println();
            
//         }
        
        
//     }
//     public static void main(String args[]){
//         inverted_half_pyramid(4);
//     }
// }

//inverted-half-pyramid-num//
// public class pattern{
//     public static void inverted_half_pyramid_num(int n){
//         for(int i=n; i>=1; i--){
//             for(int j=1;j<=i; j++){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         inverted_half_pyramid_num(5);
//     }
// }

///floyds-triangle//
// public class pattern{
//     public static void floyds_triangle(int n){
//         int count = 1;
//         for(int i=1; i<=n; i++){
//             for(int j=1;j<=i; j++){
//                 System.out.print(count+" ");
//                 count++;
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         floyds_triangle(5);
//     }
// }

//zero-one-triangle//
// public class pattern{
//     public static void zero_one_triangle(int n){
//         for(int i=1; i<=n; i++){
//             for(int j=1;j<=i; j++){
//                 if((i+j)%2 == 0){
//                     System.out.print("1");
//                 }else{
//                     System.out.print("0");
//                 }
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         zero_one_triangle(5);
//     }
// }

//buterfly pattern//
// public class pattern{
//     public static void butterfly(int n){
//         for(int i=1;i<=n; i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print("*");
//             }
//             for(int j=1; j<=2*(n-i);j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         for(int i=n; i>=1;i--){
//             for(int j=1; j<=i; j++){
//                 System.out.print("*");
//             }
//             for(int j=1; j<=2*(n-i);j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         butterfly(4);
//     }
// }

// solid_rhombus
// public class pattern{
//     public static void solid_rhombus(int n){
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=(n-i);j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=n;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         solid_rhombus(5);
//     }
// }

// hollow_rhombus
// public class pattern{
//     public static void hollow_rhombus(int n){
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=(n-i);j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=n; j++){
//                 if(i == 1 || i == n || j ==1 || j == n){
//                     System.out.print("*");
//                 }else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }

//     }
//     public static void main(String args[]){
//         hollow_rhombus(5);
//     }
// }

// diamond pattern
// public class pattern{
//     public static void diamond(int n){
//         for(int i=1;i<=n;i++){
//             for(int j=1; j<=(n-i);j++){
//                 System.out.print(" ");
//             }
//             for(int j=1; j<=(2*i)-1;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         for(int i=n;i>=1;i--){
//             for(int j=1; j<=(n-i);j++){
//                 System.out.print(" ");
//             }
//             for(int j=1; j<=(2*i)-1;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         diamond(7);
//     }
// }

