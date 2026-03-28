// import java.util.*;
// public class JavaBasic{
//         public static void printHelloWorld(){
//                 System.out.println("Hello World");
//         }
//         public static int calculateSum(int num1,int num2){
//                 int sum = num1 + num2;
//                 return sum;
//         }

//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int a = sc.nextInt();
//                 int b = sc.nextInt();
//                 int sum = calculateSum(a,b);
//                 System.out.print("sum is : " +sum);
//         }
// }


// import java.util.*;
// public class function{
//     public static int multiply(int a, int b){
//         int product = a * b;
//         return product;
//     }
//     public static void main(String args[]){
//         int a = 9;
//         int b = 9;
//         int prod = multiply(a,b);
//         System.out.println(prod);
//     }
// }

// import java.util.*;
// public class function{
//     public static int fact(int n){
//         int f =1;
//         for(int i=1;i<=n;i++){
//             f = f*i;
//         }
//         return f;
//     }
//     public static void main(String args[]){
//         int n = 5;
//         int result = fact(n);
//         System.out.println(result);
//     }
// }

// import java.util.*;
// public class function{
//     public static int fact(int n){
//         int f =1;
//         for(int i=1;i<=n;i++){
//             f = f*i;
//         }
//         return f;
//     }
//     public static int binCoeff(int n,int r){
//         int fact_n = fact(n);
//         int fact_r = fact(r);
//         int fact_nmr = fact(n-r);

//         int binCoeff = fact_n/ (fact_r * fact_nmr);
//         return binCoeff;
//     }

//     public static void main(String args[]){
//         System.out.println(binCoeff(5,2));
//     }
// }


// function overlaping//
// public class function{
//     public static int sum(int a,int b){
//         return a+b;
//     }
//     public static int sum(int a,int b,int c){
//         return a+b+c;
//     }
//     public static void main(String args[]){
//         System.out.println(sum(3,5));
//         System.out.print(sum(5,1,2));
//     }
// }


// public class function{
//     public static int sum(int a,int b){
//         return a+b;
//     }
//     public static float sum(float a,float b){
//         return a+b;
//     }
//     public static void main(String args[]){
//         System.out.println(sum(3,5));
//         System.out.println(sum(5.5f,1.5f));
//     }
// }

//isPrime or not //
// public class function{
//     public static boolean isPrime(int n){
//         boolean isPrime = true;
//         for(int i=2;i<n-1;i++){
//             if(n % i ==0){
//                 isPrime = false;
//                 break;
//             }
//         }
//         return isPrime;
//     }
//     public static void main(String args[]){
//         System.out.println(isPrime(7));
//     }
// }


//prime in rtange
// public class function{
//     public static boolean isPrime(int n){
//         boolean isPrime = true;
//         for(int i=2;i<=Math.sqrt(n);i++){
//             if(n % i ==0){
//                 isPrime = false;
//                 break;
//             }
//         }
//         return isPrime;
//     }
//     public static void primeInrange(int n){
//         for(int i=2;i<=n;i++){
//             if(isPrime(i)){
//                 System.out.print(i+" ");
//             }
//         }
//         System.out.println();
//     }
//     public static void main(String args[]){
//         primeInrange(100);
//         }
// }


//binary to decimal //
// public class function{
//     public static void binTodec(int binNum){
//         int myNum = binNum;
//         int pow = 0;        int decNum = 0;

//         while (binNum>0){
//             int lastDigit = binNum % 10;
//             decNum = decNum + (lastDigit * (int)Math.pow(2,pow));

//             pow++;
//             binNum = binNum/10;
//         }
//         System.out.println("decimal of "+ myNum+" ="+decNum);
//     }
//     public static void main(String args[]){
//         binTodec(101);
//     }
// }

//decimal to binary //
public class function{
    public static void decToBin(int n){
        int pow =0;
        int binNum = 0;
        int myNum =n;
        while(n>0){
            int rem = n % 2;
            binNum = binNum +(rem *(int)Math.pow(10,pow));
            pow++;
            n =n/2;
        }
        System.out.println("binary form of "+myNum+" ="+binNum);
    }
    public static void main(String args[]){
        decToBin(12);
    }
}