//  import java.util.*;
 
//  public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        // String input = sc.next();
        // System.out.print(input);

        // String name = sc.nextLine();
        // System.out.println(name);

        // int number = sc.nextInt();
        // System.out.println(number);

        // float price = sc.nextFloat();
        // System.out.print(price);

        // double price = sc.nextDouble();
        // System.out.print(price);

        // long num = sc.nextLong();
        // System.out.print(num);

        // short n = sc.nextShort();
        // System.out.print(n);

        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int product = a*b;
        // System.out.print(product);

        // float r = sc.nextFloat();
        // float area = 3.14f*r*r;
        // System.out.print(area);

        // float a =23.12f;
        // int b = (int)a;
        // System.out.print(b);
//     }
//  }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         int a=10;
//         int b=--a;
//         System.out.println(a);
//         System.out.print(b);
//     }
// }


// public class Test {
//     public static void main(String[] args){
//         int x = 2, y = 5;
//         int exp1 = (x * y / x);
//         int exp2 = (x * (y / x));
//         System.out.println(exp1 );
//         System.out.print(exp2);
//         }
//     }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         int age=19;
//         if(age>=18){
//             System.out.print("Adult can:drive,vote");
//         }
//         else {
//             System.out.print("yor are not adult");
//         }
//     }
// }


// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         int a=1;
//         int b=10;

//         if(a>b){
//             System.out.print("a is largest of 2");
//         }else{
//             System.out.print("b is largest of 2");
//         }
//     }

// }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int number = sc.nextInt();

//         if(number % 2 == 0){
//             System.out.print("even");
//         }else{
//             System.out.print("odd");
//         }
//     }
// }


// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int income = sc.nextInt();
//         int tax;
//         if(income<500000){
//             tax = 0;
//         }else if(income >=500000 && income<1000000){
//             tax = (int)(income *0.2);
//         }else{
//             tax = (int) (income *0.3);
//         }
//         System.out.print("your tax is :"+ tax );
//     }
// }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         int num = sc.nextInt();
//         System.out.print(num);

//         String type = ((num%2)==0)?"even":"odd";
//         System.out.println(type);
        
//     }
// }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         int marks = sc.nextInt();
        

//         String status = marks>=33?"pass":"fail";
//         System.out.print(status);

//     }
// }


// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         System.out.println(num);

//         switch(num){
//             case 1:System.out.println("samosa");
//             break;
//             case 2:System.out.println("burger");
//             break;
//             case 3:System.out.println("shake");
//             break;
//             default:System.out.println("we realize we are dreaming");
//         }
//     }
// }


//calculator
// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter a:");
//         int a = sc.nextInt();
//         System.out.print("enter b:");
//         int b = sc.nextInt();
//         System.out.print("enter operator:");
//         char operator = sc.next().charAt(0);
        

//         switch(operator){
//             case '+':System.out.println(a+b);
//                         break;
//             case '-':System.out.println(a-b);
//                         break;

//             case '*':System.out.println(a*b);
//                         break;
//             case '/':System.out.println(a/b);
//                         break;
//             case '%':System.out.println(a%b);
//                         break;
//             default :System.out.println("wrong operator");

//         }
//     }
// }


// while loop
// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         int counter = 0;
//         while (counter <100){
//             System.out.println("Hello world");
//             counter++;
//         }
//         System.out.print("printer hello world 100x");
//     }
// }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         int counter = 0;
//         while (counter <100){
//             System.out.println(counter);
//             counter++;
//         }  
//     }
// }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter range:");
//         int range = sc.nextInt();
//         int counter = 0;
//         while (counter <= range){
//             System.out.println(counter);
//             counter++;
//         }
//     }
// }

// import java.util.*;
// public class JavaBasic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter range:");
//         int n = sc.nextInt();
//         int sum = 0;
//         int i = 1;
//         while (i <= n){
//             sum = sum+i;
//             i++;
//         }
//         System.out.println("sum:"+sum);
//     }
// }

//for loop
// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 for (int i=1; i<=10; i++){
//                         System.out.println("hello world");
//                 }
//         }
// }


// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 int n = 10899;
                
//                 while(n>0){
//                         int lastDigit = n % 10;
//                         System.out.print(lastDigit+" ");
//                         n = n/10;
//                 }
//                 System.out.println();
//         }
// }

// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 int n = 10899;
//                 int rev=0;

//                 while (n >0){
//                         int lastDigit = n % 10;
//                         rev = (rev*10)+lastDigit;
//                         n = n/10;
//                 }
//                 System.out.println(rev);
//         }
// }

// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 int counter = 1;
//                 do{
//                         System.out.println("Hello World");
//                         counter++;
//                 }while (counter <=10);
//         }
// }
// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
                
//                 do{
//                         System.out.println("enter number:");
//                         int num =sc.nextInt();
//                         if(num % 10 == 0){
//                                 break;
//                         }
//                         System.out.println(num);
//                 }while(true);

                
//         }
// }

// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
                
//                 do{
//                         System.out.print("enter number:");
//                         int num =sc.nextInt();
//                         if(num % 10 == 0){
//                                 continue;
//                         }
//                         System.out.println(num);
//                 }while(true);

                
//         }
// } 

// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 System.out.print("enter number:");
//                 int n = sc.nextInt();

//                 if(n ==2){
//                         System.out.print("n is prime");
//                 }else{
//                         boolean isPrime = true;
//                 for(int i=2;i<=n-1;i++){
//                         if(n % i == 0){
//                                 isPrime = false;
//                         }
//                 }
//                 if(isPrime == true){
//                         System.out.print("n is prime");
//                 }else{
//                         System.out.print("n is not prime");
//                 }

//                 }
//         }
// }
// import
//  java.util.*;
// public class JavaBasic{
//         public static void main(String args[]) {
//                 for(int line=1; line<=4; line++){
//                         for(int str=1; str<=line; str++) {
//                                 System.out.print("*");
//                         }
//                         System.out.println();
//                 }
//         }
// }

// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]) {
//                 for(int line=10; line>=1; line--){
//                         for(int str=1; str<=line; str++) {
//                                 System.out.print("*");
//                         }
//                         System.out.println();
//                 }
//         }
// }

// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]) {
//                 int n = 4;
//                 for(int line=1; line<=4; line++){
//                         for(int str=1; str<=4-line+1; str++) {
//                                 System.out.print("*");
//                         }
//                         System.out.println();
//                 }
//         }
// }


// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]) {
//                 for(int line=1; line<=4; line++){
//                         for(int str=1; str<=line; str++) {
//                                 System.out.print(str);
//                         }
//                         System.out.println();
//                 }
//         }
// }

// import java.util.*;
// public class JavaBasic{
//         public static void main(String args[]){
//                 int n = 4;
//                 char ch = 'A';

//                 for(int line=1;line<=4;line++){
//                         for(int chars=1;chars<=line; chars++){
//                                 System.out.print(ch);
//                                 ch++;
//                         }
//                         System.out.println();
                        
//                 }
                
//         }
// }

