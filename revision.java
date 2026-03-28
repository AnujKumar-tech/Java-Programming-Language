// import java.util.*;
// public class revision{
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);
        // System.out.println("enter your number:");
        // // String input = sc.nextLine();
        // // System.out.println(input);
        // // boolean number = sc.nextBoolean();
        // // System.out.println(number);

        // float a= 34.5f;
        // int b = (int)a;
        // System.out.println(b);
        // int x = 2,y=5;
        // int exp1 = (x*y/x);
//         // System.out.println(exp1);
//         System.out.println("enter a:");
//         int a = sc.nextInt();
//         System.out.println("enter b:");
//         int b =sc.nextInt();
//         System.out.println("enter operator:");
//         char operator = sc.next().charAt(0);

//         switch(operator){
//             case '+':System.out.println(a+b);
//             break;
//             case '-':System.out.println(a-b);
//             break;
//             case'*':System.out.println(a*b);
//             break;
//             case'/':System.out.println(a/b);
//             default:System.out.println("wrong operators");

//         }
//     }
// }


// import java.util.*;
// public class revision{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter number:");
//         int n = sc.nextInt();
//         int rev = 0;
//         while(n>0){
//             int lastDigit = n%10;
//             rev = (rev*10)+lastDigit;
//             n = n/10;
//         }
//         System.out.println(rev);
//     }
// }

// import java.util.*;
// public class revision{
//     // public static int calculateSum(int a,int b){
    //     int sum = a+b;
    //     return sum;
    // }

    // public static void swap(int a,int b){
    //     int temp = a;
    //     a = b;
    //     b = temp;
    //     System.out.println("a="+a);
    //     System.out.println("b="+b);
    // }
//     public static 

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a:");
//         int a = sc.nextInt();
//         System.out.println("enter b:");
//         int b = sc.nextInt();
//         // int sum = calculateSum(a,b);
//         // System.out.println(sum);
//         swap(a,b);
        
//     }
// }

// public class revision{
//     public static boolean isPrime(int n){
//         boolean isPrime = true;
//         for(int i = 2;i<n-1;i++){
//             if(n%i == 0){
//                 isPrime = false;
//                 break;
//             }
//         }
//         return isPrime;
//     }
//     public static void main(String args[]){
//         System.out.println(isPrime(12));
//     }
// }

// import java.util.*;
// public class revision{
//     public static void update(int marks[]){
//         for(int i=0;i<marks.length;i++){
//             marks[i] = marks[i]+1;
//         }
//     }
//     public static void main(String args[]){
//         int marks[] = new int[5];
//         // String fryits[]={"apple","banana","mango"};
//         Scanner sc = new Scanner(System.in);
//         // marks[0] = sc.nextInt();
//         // marks[1] = sc.nextInt();
//         // marks[2] =sc.nextInt();
//         for(int i=0;i<marks.length;i++){
//             marks[i]= sc.nextInt();
//         }
//         update(marks);
//         // System.out.println(marks[0]);
//         // System.out.println(marks[1]);
//         // System.out.println(marks[2]);
//         for(int i=0;i<marks.length;i++){
//             System.out.println(marks[i]);
//         }
//         System.out.println();

//     }
// }

// import java.util.*;
// public class revisoin{
//     public static int linearSearch(int numbers[], int key){
//         for(int i=0;i<numbers.length;i++){
//             if(numbers[i] == key){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]){
//         int numbers[]={3,4,7,8,9};
//         int key = 1;
//         int index = linearSearch(numbers,key);
//         if(index == -1){
//             System.out.println("not found");
//         }else{
//             System.out.println("key is at index:"+index);
//         }
//     }
// }

// import java.util.*;
// public class revisoin{
//     public static int getlargest(int numbers[]){
//         int largest = Integer.MIN_VALUE;
//         int smallest = Integer.MAX_VALUE;
//         for(int i=0;i<numbers.length;i++){
//             if(largest<numbers[i]){
//                 largest = numbers[i];
//             }
//             if(smallest>numbers[i]){
//                 smallest = numbers[i];
//             }
//         }
//         System.out.println("smallest nuber is:"+smallest);
//         return largest;
//     }
//     public static void main(String args[]){
//         int numbers[]={32,54,76,98};

//         System.out.println("largest nuber is:"+getlargest(numbers));
//     }
// }

// import java.util.*;
// public class revisoin{
//     public static int binarySearch(int numbers[],int key){
//         int start = 0,end=numbers.length-1;
//         while(start<=end){
//             int mid = (start+end)/2;
//             if(numbers[mid]==key){
//                 return mid;
//             }
//             if(numbers[mid]<key){
//                 start = mid+1;
//             }
//             else{
//                 end = mid-1;
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]){
//         int numbers[]={32,54,76,98};
//         int key = 54;
//         System.out.println("index for key is:"+binarySearch(numbers,key));
//     }
// }

// import java.util.*;
// public class revisoin{
//     public static void reverse(int numbers[]){
//         int first = 0,last=numbers.length-1;
//         while(first<last){
//             int temp = numbers[first];
//             numbers[last]=numbers[first];
//             numbers[first]=temp;

//             first ++;
//             last--;
//         }
//     }
//     public static void main(String args[]){
//         int numbers[]={32,54,76,98};
//         reverse(numbers);
//         for(int i=0;i<numbers.length;i++){
//             System.out.print(numbers[i]+" ");
//         }
//         System.out.println();
//     }    

// }

// import java.util.*;
// public class revision{
//     public static void printPairs(int numbers[]){
//         int tp = 0;
//         for(int i=0;i<numbers.length;i++){
//             int curr = numbers[i];
//             for(int j=i+1;j<numbers.length;j++){
//             System.out.print("("+curr+","+numbers[j]+")");
//             tp++;
//         }
//         System.out.println();
//         }
//         System.out.println("total pairs:"+tp);
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10};
//         printPairs(numbers);
//     }
// }

// import java.util.*;
// public class revision{
//     public static void printSubarrays(int numbers[]){
//         int currSum = 0;
//         int maxSum = Integer.MIN_VALUE;
//         prefix[0] = numbers[0];
//         int prefix[] = new int[numbers.length];
//         for(int i=0;i<numbers.length;i++){
//             int start =i;
//             for(int i=1;i<prefix.length;i++){
//             }
//             for(int j=i;j<numbers.length;j++){
//                 int end =j;
//                 currSum = 0;
//                 // for(int k = start; k<=end;k++){
//                 //     currSum +=numbers[k];
//                 // }
//                 System.out.println(currSum);
//                 if(maxSum < currSum){
//                     maxSum = currSum;
//                 }
//             }
//         }
//         System.out.println("max sum = "+maxSum);
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10};
//         printSubarrays(numbers);
//     }
// }

// import java.util.*;
// public class revision{
//     public static int trappedRainwater(int height[]){
//         int n = height.length;
//         int leftMax[] = new int[n];
//         leftMax[0] = height[0];
//         for(int i=1;i<n;i++){
//             leftMax[i]=Math.max(height[i],leftMax[i-1]);
//         }
//         int rightMax[] = new int[n];
//         rightMax[n-1] = height[n-1];
//         for(int i= n-2;i>=0;i--){
//             rightMax[i]=Math.max(height[i],rightMax[i+1]);
//         }
//         int trappedwater = 0;
//         for(int i=0;i<n;i++){
//             int waterLevel = Math.min(leftMax[i],rightMax[i]);

//             trappedwater += waterLevel - height[i];
//         }
//         return trappedwater;
//     }
//     public static void main(String args[]){
//         int height[]={4,2,0,6,3,2,5};
//         System.out.println(trappedRainwater(height));
//     }
// }

// public class revision{
//     public static boolean trueORfalse(int nums[]){
//         for(int i=0;i<nums.length-1;i++){
//             for(int j=i+1;j<nums.length;j++){
//                 if(nums[i]==nums[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         int nums[]={1,2,3,4};
//         System.out.println(trueORfalse(nums));

//     }
// }

// import java.util.Arrays;
// public class revision{
//     public static void printSort(int nums[]){

//     }
//     public static void main(String args[]){
//         int nums[]={2,4,5,1,6};
//         Arrays.sort(nums);
//         printSort(nums);
//     }
// }

// import java.util.Arrays;

// public class revision {
//     public static void main(String[] args) {
//         int[] arr = {5, 3, 8, 1, 2};

//         // In-built sort method
//         Arrays.sort(arr);

//         // Print sorted array
//         System.out.println("Sorted array: " + Arrays.toString(arr));
//     }
// }


// import java.util.*;
// public class revision{
//     public static boolean search(int matrix[][],int key){
//         for(int i=0;i<matrix.length;i++){
//             for(int j = 0;j<matrix[0].length;j++){
//                 if(matrix[i][j] == key){
//                     System.out.println("found at cell("+ i +","+j+")");
//                     return true;
//                 }
//             }
//         }
//         System.out.println("not found");
//         return false;
//     }
//     public static void main(String args[]){
//         int matrix[][] = new int[3][3];
//         int n=matrix.length,m=matrix[0].length;
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<n;i++){
//             for(int j = 0;j<m;j++){
//                 matrix[i][j]=sc.nextInt();
//             }
//         }
//         for(int i=0;i<n;i++){
//             for(int j = 0;j<m;j++){
//                 System.out.print(matrix[i][j]+" ");
//             }
//             System.out.println();
//         }
//         search(matrix,5);
        
//     }
// }

// import java.util.*;
// public class revision{
//     public static void printSpiral(int matrix[][]){
//         int startRow = 0;
//         int startCol = 0;
//         int endRow = matrix.length-1;
//         int endCol = matrix[0].length-1;
//         while(startRow <= endRow && startCol <= endCol){
//             for(int j=0;j<=endCol;j++){
//                 System.out.print(matrix[startRow][j]+" ");
//             }
//             for(int i=0;i<endRow;i++){
//                 System.out.print(matrix[i][endCol]+" ");
//             }
//             for(int j=endCol-1;j>=startCol;j--){
//                 if(startRow==endRow){
//                     break;
//                 }
//                 System.out.print(matrix[endRow][j]+" ");
//             }
//             for(int i=endRow;i>=startRow+1;i--){
//                 if(startCol == endCol){
//                     break;
//                 }
//                 System.out.print(matrix[i][startCol]+" ");
//             }
//             startCol++;
//             startRow++;
//             endCol--;
//             endRow--;
//         }
//         System.out.println();
//     }
//     public static void main(String args[]){
//         int matrix[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
//         printSpiral(matrix);
//     }
// }

// public class revision{
//     public static void main(String args[]){
//         int array[][]={{4,7,8},{8,8,7}};
//         int count7=0;
//         for(int i=0;i<array.length;i++){
//             for(int j=0;j<array[0].length;j++){
//                 if(array[i][j]==7){
//                     count7++;
//                 }
//             }
//         }
//         System.out.println("count :"+count7);
//     }
// }

// import java.util.*;
// public class revision{
//     public static void printLetters(String name){
//         for(int i =0;i<name.length();i++){
//             System.out.print(name.charAt(i)+" ");
//         }
//         System.out.println();
//     }
//     public static void main(String args[]){
//         // String str = "abcd";
//         // String str2 = new String("xyx");
//         Scanner sc = new Scanner(System.in);
//         String name;
//         name = sc.next();
//         System.out.println(name);
//         printLetters(name);
//     }
// }

// import java.util.*;
// public class revision{
//     public static boolean CheckPalindrome(String str){
//         for(int i=0;i<str.length()/2;i++){
//             if(str.charAt(i)!=str.charAt(str.length()-1-i)){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args[]){
//         String str = "racecar";
//         System.out.print(CheckPalindrome(str));
//     }
// }

// import java.util.*;
// public class revision{
//     public static float GetShortestPath(String path){
//         int x=0, y=0;
//         for(int i=0;i<path.length();i++){
//             char dir = path.charAt(i);
//                 if(dir == 'S'){
//                     y--;
//                 }else if(dir == 'W' ){
//                     y--;
//                 }else if(dir == 'E'){
//                     x++;
//                 }else{
//                     x++;
                
//             }
//         }
//             int X2=x*x;
//             int Y2=y*y;
//             return (float)Math.sqrt(X2 + Y2);
//     }
//     public static void main(String args[]){
//          String path = "WNEENESENNN";
//          System.out.println(GetShortestPath(path));
//     }
// }


// public class strings{
//     public static String substring(String str,int si,int ei){
//         String substr = "";
//         for(int i=si;i<ei;i++){
//             substr += str.charAt(i);
//         }
//         return substr;
//     }

//     public static void main(String args[]){
//         String str = "Helloworld";
//         // System.out.println(substring(str, 0, 5));
//         System.out.println(str.substring(0,5));
//     }
// }


public class revision{
    public static int find(int arr[],int key){
        int st = 0, ed = arr.length-1;
        while(st <= ed){
            
            int mid = (st+ed)/2;
            if (arr[mid] == key){
                return mid;
            }
            if (arr[mid]<key){
                st = mid+1;
            }else{
                ed = mid-1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[]={2,4,3,7,8,14,23,5};
        int key = 3;
        System.out.println(find(arr,key));
    }
}