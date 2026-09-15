//Binary AND
// import java.util.*;
// public class BitManipulation{
//     public static void main(String args[]){
//     System.out.println(5 & 6);

//     }
// }

// import java.util.*;
// public class BitManipulation{
//     public static void main(String args[]){
//     System.out.println(5 & 6);

//     }
// }

//Binary OR
// import java.util.*;
// public class BitManipulation{
//     public static void main(String args[]){
//     System.out.println(5 | 6);
//     }
// }

//Binary XOR
// import java.util.*;
// import java.util.*;
// public class BitManipulation{
//     public static void main(String args[]){
//     System.out.println(5 ^ 6);

//     }
// }

//Binary One's Complementary
// import java.util.*;
// public class BitManipulation{
//     public static void main(String args[]){
//     System.out.println(~0);

//     }
// }

//Binary Left Shift
// import java.util.*;
// public class BitManipulation{
//     public static void main(String args[]){
//     System.out.println(5<<2);

//     }
// }

//Binary Right Shift
import java.util.*;
public class BitManipulation{
    public static void main(String args[]){
    System.out.println(6>>1);

    }
}

// Q-Even OR Odd
// public class BitManipulation{
//     public static void oddOreven(int n){
//         int bitMask = 1;
//         if((n & bitMask) == 0){
//             System.out.println("even number");
//         }else{
//             System.out.println("odd number");
//         }
//     }
//     public static void main(String args[]){
//         oddOreven(18);
//         oddOreven(7);
//     }
// }


//Get Ith bit
// public class BitManipulation{
//     public static int getIthBit(int n, int i){
//         int bitMask = 1<<i;
//         if((n & bitMask)== 0){
//             return 0;
//         }else{
//             return 1;
//         }
//     }
//     public static void main(String args[]){
//         System.out.println(getIthBit(10,2));
//     }
// }


// //set Ith bit
// public class BitManipulation{
    // public static int setIthBit(int n, int i){
    //     int bitMask = 1<<i;
    //     return n | bitMask;
    // }
//     public static void main(String args[]){
//         System.out.println(setIthBit(10,2));
//     }
// }

//clear Ith bit
// public class BitManipulation{
//     public static int clearIthBit(int n, int i){
//         int bitMask = ~(1<<i);
//         return n & bitMask;
//     }
//     public static void main(String args[]){
//         System.out.println(clearIthBit(10,1));
//     }
// }


//update ith bit
// public class BitManipulation{
//     public static int setIthBit(int n, int i){
//         int bitMask = 1<<i;
//         return n | bitMask;
//     }
//     public static int clearIthBit(int n, int i){
//         int bitMask = ~(1<<i);
//         return n & bitMask;
//     }
//     public static int updateIthBit(int n, int i, int newBit){
//         if(newBit == 0){
//             return clearIthBit(n,i);
//         }else{
//             return setIthBit(n,i);
//         }
//     }
//     public static void main(String args[]){
//         System.out.println(updateIthBit(10,2,1));
//     }
// }

//another approach
// public class BitManipulation{
    
//     public static int clearIthBit(int n, int i){
//         int bitMask = ~(1<<i);
//         return n & bitMask;
//     }
//     public static int updateIthBit(int n, int i, int newBit){
//         n = clearIthBit(n,i);
//         int bitMask =  newBit<<i;
//         return n|bitMask;
//     }
//     public static void main(String args[]){
//         System.out.println(updateIthBit(10,2,1));
//         }
// }

//Clear last i beat
// public class BitManipulation{
//     public static int clearIBit(int n, int i){
//         int bitMask = (~0)<<i;
//         return n & bitMask;
//     }
//     public static void main(String args[]){
//         System.out.println(clearIBit(15,2));
//     }
// }

//Clear Bit of range
// public class BitManipulation{
//     public static int clearBitsinRange(int n, int i,int j){
//         int a = ((~0)<<(j+1));
//         int b = (1<<i)-1;
//         int bitMask = a|b;
//         return n & bitMask;
//     }
//     public static void main(String args[]){
//         System.out.println(clearBitsinRange(10,2,4));
//     }
// }

//Q-Check if a number is  power of 2 or not
// public class BitManipulation{
//     public static boolean isPowerOfTwo(int n){
//         return (n&(n-1)) == 0;
//     }
//     public static void main(String args[]){
//         System.out.println(isPowerOfTwo(15));
//     }
// }

//Q-Count Set Bits in A number
// public class BitManipulation{
//     public static int countSetBits(int n){
//         int count = 0;
//         while(n>0){
//             if((n&1)!=0){
//                 count++;
//             }
//             n = n>>1;
//         }
//         return count;
//     }
//     public static void main(String args[]){
//         System.out.println(countSetBits(10));
//     }
// }


///Fast Exponentiation
// public class BitManipulation{
//     public static int fastExpo(int a, int n){
//         int ans = 1;
//         while(n > 0){
//             if((n & 1) != 0){
//                 ans = ans * a;
//             }
//             a = a*a;
//             n = n>>1;
//         }
//         return ans;
//     }
//     public static void main(String args[]){
//         System.out.println(fastExpo(5,3));

//     }
// }


///bit Manipulation question practice
// public class BitManipulation{
//     public static void main(String args[]){
//         int x = 3, y = 4;
//         System.out.println("before swap number x=" + x + "y=" + y);
//         x = x ^ y;
//         y = x ^ y;
//         x = x ^ y;

//         System.out.println("after swap number x =" + x + "y = " + y);
//     }
// }



// public class BitManipulation{
//     public static void main(String args[]){
//         int x = 6;
//         System.out.println(x + " +" + 1 + " is "+ -~x);
//     }
// }


// public class BitManipulation{
//     public static void main(String args[]){
//         for(char ch = 'A'; ch <= 'Z'; ch++){
//             System.out.print((char)(ch | ' '));
//         }
//     }
// }