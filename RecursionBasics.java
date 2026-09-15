//Print numbers from n to 1
// public class RecursionBasics{
//     public static void printDec(int n){
       
//         //baseCase
//         if(n==1){
//             System.out.println(n);
//             return;
//         }
//         System.out.print(n+" ");
//         printDec(n-1);
//     }
//     public static void main(String args[]){
//         int n = 10;
//         printDec(n);
//     }
// }

//Print numbers from 1 to 10
// public class RecursionBasics{
//     public static void printInc(int n){
       
//         //baseCase
//         if(n==1){
//             System.out.print(n+" ");
//             return;
//         }
//         printInc(n-1);
//         System.out.print(n+" ");
//     }
//     public static void main(String args[]){
//         int n = 10;
//         printInc(n);
//     }
// }

//print factorial of a number n
// public class RecursionBasics{
//     public static int fact(int n){
//         if(n == 0){
//             return 1;
//         }
//         int fnm1 = fact(n-1);
//         int fn = n*fnm1;
//         return fn;
//     }
//     public static void main(String args[]){
//         int n = 5;
//         System.out.println(fact(n));
//     }
// }

//print sum of first n natural numbers
// public class RecursionBasics{
//     public static int sum(int n){
//         if(n == 1){
//         return 1;
//         }
//         int Snm1 = sum(n-1);
//         int sum = n+Snm1;
//         return sum;
//     }
//     public static void main(String args[]){
//         int n = 5;
//         System.out.println(sum(n));
//     }
// }

//Print Fibonacci number
// public class RecursionBasics{
//     public static int PrintFib(int n){
//         if(n == 0 || n == 1){
//         return n;
//         }
//         int Fibnm2 = PrintFib(n-2);
//         int Fibnm1 = PrintFib(n-1);
//         int Fibn = Fibnm1+Fibnm2;
//         return Fibn;
//     }
//     public static void main(String args[]){
//         int n = 25;
//         System.out.println(PrintFib(n));
//     }
// }

//Check if array is sorted or not
// public class RecursionBasics{
//     public static boolean isSorted(int arr[],int i){
//         if(i == arr.length-1){
//             return true;
//         }
//         if(arr[i] > arr[i+1]){
//             return false;
//         }
//         return isSorted(arr,i+1);
//     }
//     public static void main(String args[]){
//         int arr[]={1,2,3,5,4};
//         System.out.println(isSorted(arr,0));
//     }
// }

//Check first Occurence
// public class RecursionBasics{
//     public static int firstOccurance(int arr[],int key,int i){
//         if(i == arr.length){
//             return -1;
//         }
//         if(arr[i] == key){
//             return i;
//         }
//         return firstOccurance(arr,key,i+1);
//     }
//     public static void main(String args[]){
//         int arr[]={8,3,6,9,5,10,2,5,3};
//         System.out.println(firstOccurance(arr,5,0));
//     }
// }

//Check Last Occurence
// public class RecursionBasics{
//     public static int lastOccurance(int arr[],int key,int i){
//         if(i == arr.length){
//             return -1;
//         }
//         int isFound = lastOccurance(arr,key,i+1);
//         if(isFound == -1 && arr[i] == key){
//             return i; 
//         }
//         return isFound;
//     }
//     public static void main(String args[]){
//         int arr[]={8,3,6,9,5,10,2,5,3};
//         System.out.println(lastOccurance(arr,5,0));
//     }
// }

//print X to power n
// public class RecursionBasics{
//     public static int power(int x,int n){
//         if(n == 0){
//             return 1;
//         }
//         // int xnm1 = power(x,n-1);
//         // int xn = x * xnm1;
//         // return xn;
        
//         return x * power(x,n-1);
//     }
//     public static void main(String args[]){
//        System.out.println(power(2,10));
//     }
// }

//optimized
// public class RecursionBasics{
//     public static int optimizedpower(int a,int n){
//             if(n == 0){
//                 return 1;
//             }
//             int halfPowerSq = optimizedpower(a,n/2)*optimizedpower(a,n/2);

//             //n is odd
//             if(n % 2 != 0){
//                 halfPowerSq = a * halfPowerSq;
//             }
//             return halfPowerSq;
//     }
//     public static void main(String args[]){
//         int a = 2;
//         int n = 10;
//        System.out.println(optimizedpower(a,n));
//     }
// }

//more optimized
// public class RecursionBasics{
//     public static int optimizedpower3(int a,int n){
//             if(n == 0){
//                 return 1;
//             }
//             int halfPower = optimizedpower3(a,n/2);
//             int halfPowerSq = halfPower * halfPower;
//             //n is odd
//             if(n % 2 != 0){
//                 halfPowerSq = a * halfPowerSq;
//             }
//             return halfPowerSq;
//     }
//     public static void main(String args[]){
//         int a = 2;
//         int n = 10;
//        System.out.println(optimizedpower3(a,n));
//     }
// }

// Tiling Problem(givem a " 2 x n" board and tiles of size"2 x 1,
// count tht number of ways to tht given board using the 2 x 1 tiles.)

// public class RecursionBasics{
//     public static int TilingProblem(int n){//2 x n (floor size)
//     //base case
//     if(n == 0 || n == 1){
//         return 1;
//     }
//     //vertical choice
//     int fnm1 = TilingProblem(n-1);
//     //horizontal choice
//     int fnm2 = TilingProblem(n-2);

//     int totWays = fnm1 + fnm2;
//     return totWays;
//     }
//     public static void main(String args[]){
//         System.out.println(TilingProblem(4));
//     }
// }

//Remove Duplicates in a string 
// public class RecursionBasics{
//     public static void removeDuplicates(String str, int idx,StringBuilder newStr , boolean map[]){
//             if(idx == str.length()){
//                 System.out.println(newStr);
//                 return;
//             }
//             char currChar = str.charAt(idx);
//             if(map[currChar-'a'] == true){
//                 //duplicate
//                 removeDuplicates(str,idx+1,newStr,map);
//             }else{
//                 map[currChar-'a'] = true;
//                 removeDuplicates(str,idx+1,newStr.append(currChar),map);
//             }
//         }
//     public static void main(String args[]){
//         String str ="appnacollege";
//         removeDuplicates(str,0,new StringBuilder(""),new boolean[26]);
//     }
// }

//Friends pairig problem(Given n friends, each one can remain single or can be paired up with some other
// friend. Each friend can be paired only once. Find out the total number of ways in
// which friends can remain single or can be paired up.)

// public class RecursionBasics{
//     public static int FriendsPairing(int n){
//         if( n == 1 || n == 2){
//             return n;
//         }
//         // //single
//         // int fnm1 = FriendsPairing(n-1);
//         // //pair
//         // int fnm2 = FriendsPairing(n-2);
//         // int pairWays = (n-1)*fnm2;
//         // //totWaya
//         // int totWays = fnm1 + pairWays;
//         // return totWays;

//         return FriendsPairing(n-1)+(n-1)*FriendsPairing(n-2);
//     }
//     public static void main(String args[]){
//         System.out.println(FriendsPairing(3));
//     }
// }


//Binary Strings Problem
// Print all binary strings of size N without consecutive ones.
// public class RecursionBasics{
//     public static void printBinStrings(int n,int lastPlace,String str){
//         if(n == 0){
//             System.out.println(str);
//             return;
//         }
//         printBinStrings(n-1,0,str+"0");
//         if(lastPlace == 0){
//             printBinStrings(n-1,1,str+"1");
//         }
        
//     }
//     public static void main(String args[]){
//         printBinStrings(3,0,"");
//     }
// }


//Recursion practice question
// 1st question
// public class RecursionBasics{
//     public static void AllOccurences(int arr[],int key,int i){
//         if(i == arr.length){
//             return;
//         }
//         if(arr[i] == key){
//             System.out.print(i+" ");
//         }
//         AllOccurences(arr,key,i+1);
//     }
//     public static void main(String args[]){
//         int arr[] = {3,2,4,5,6,2,7,2,2};
//         int key = 2;
//         AllOccurences(arr,2,0);
//         System.out.println();
//     }
// }


//2nd question
// public class Solution {
//     static String digits [] = {"zero", "one", "two", "three", "four", "five", "six","seven", "eight", "nine"};
//     public static void printDigits (int number) {

//         if (number == 0) {
//             return;
//         }
//         int lastDigit = number%10;
//         number = number/10;
//         printDigits (number);
//         System.out .print (digits [lastDigit]+" ") ;
//     }
//     public static void main (String [] args) {
//         int number = 1947;
//         printDigits (number) ;
//         System.out .println () ;
//     }
// }

//3rd question
// public class RecursionBasics{
//     public static int length(String str){
//         if(str.length() == 0){
//             return 0;
//         }
//         return length(str.substring(1)) + 1;
//     }
//     public static void main(String args[]){
//         String str = "abcde";
//         System.out.println(length(str));
//     }
// }

//4th question
// public class RecursionBasics{
    
//     public static void main(String args[]){
//         String str = "abcad";
//         System.out.println(length(str));
//     }
// }

//5th question
public class RecursionBasics{
    public static void towerOfHanoi(int n,String src,String helper,String dest ){
        if(n == 1){
            System.out.println("transfer disk "+n+" from "+src+" to "+dest);
            return; 
        }
        towerOfHanoi(n-1,src,dest,helper);
        System.out.println("transfer disk "+n+" from "+src+" to "+dest);
        towerOfHanoi(n-1,helper,src,dest);
    }
    public static void main(String args[]){
        int n = 3;
        towerOfHanoi(n,"S","H","D");
    }
}


