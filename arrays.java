// import java.util.*;
// public class arrays{
//     public static void main(String args[]){
//         int marks[]= new int [50];

//         int number[]= {4,5,6};

//         String fruits[] = {"apple","mango","orange"};
//     }
// }


// import java.util.*;
// public class arrays{
//     public static void main(String args[]){
//         int marks[]= new int [100];
//         Scanner sc = new Scanner(System.in);

        // marks[0] = sc.nextInt();
        // marks[1] = sc.nextInt();
        // marks[2] = sc.nextInt();

        // System.out.println("length of array:"+marks.length);

        // System.out.println("phy:"+marks[0]);
        // System.out.println("chem:"+marks[1]);
        // System.out.println("math:"+marks[2]);
        // marks[2]=100;
        // System.out.println("math:"+marks[2]);
        
        // marks[2]=marks[2]+1;
        // System.out.println("math:"+marks[2]);

        // int percentage =(marks[0]+marks[1]+marks[2])/3;
        // System.out.println("percentage="+percentage+"%");
//     }


// import java.util.*;
// public class arrays{
//     public static void update(int marks[]){
//         for(int i=0;i<marks.length; i++){
//             marks[i] = marks[i]+1;
//         }
//     }
//     public static void main(String args[]){
//         int marks[]={97,98,99};
//         update(marks);

//         for(int i=0;i<marks.length;i++){
//             System.out.println(marks[i]+" ");
//         }
//         System.out.println();
//     }
// }

///linear Search///
// import java.util.*;
// public class arrays{
//     public static int linearSearch(int numbers[],int key){
//         for(int i=0;i<numbers.length;i++){
//             if(numbers[i] == key){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10,12,14,16};
//         int key = 20;
//         int index = linearSearch(numbers,key);
//         if(index == -1){
//             System.out.println("not found");
//         }else{
//             System.out.println("key is at index:"+index);
//         }
//     }
// }


// import java.util.*;
// public class arrays{
//         public static String linearSearch(String menu[],String key){
//                 for(int i=0;i<=menu.length;i++){
//                         if(menu[i] == key){
//                                 return i;
//                         }
//                 }
//                 return -1;
//         }

//         public static void main(String args[]){
//                 String menu[]={"dosa","chole bature","jalebi"};
//                 String key = "chole bature";
//                 int index = linearSearch(menu,key);
//                 if(index == -1){
//                         System.out.println("not found");
//                 }else{
//                         System.out.println("key is found at index ;"+index);
//                 }
//         }
// }


///largest number///    
// public class arrays{
//         public static int getlargest(int numbers[]){

//                 int largest = Integer.MIN_VALUE; //-INFINITY
//                 int smallest = Integer.MAX_VALUE;

//                 for (int i=0;i<numbers.length;i++){
//                         if(largest < numbers[i]){
//                                 largest = numbers[i];
//                         }
//                         if(smallest > numbers[i]){
//                                 smallest = numbers[i];
//                         }
//                 }
//                 System.out.println("smallest value is :"+smallest);
//                 return largest;
        
//         }
//         public static void main(String args[]){
//                 int numbers[]={1,2,6,3,5};
//                 System.out.println("largest value is:"+getlargest(numbers));
//         }

// }


// //binary search//
// public class arrays{
//         public static int  binarySearch(int numbers[], int key){
//                 int start = 0,end = numbers.length-1;
//                 while(start <=end){
//                         int mid = (start + end)/2;

//                         if(numbers[mid] == key){
//                                 return mid;
//                         }
//                         if(numbers[mid]<key){
//                                 start = mid+1;
//                         }else{
//                                 end = mid-1;
//                         }
//                 }
//                 return -1;
//         }
//         public static void main(String args[]){
//                 int numbers[] ={2,4,6,8,10,12,14};
//                 int key = 4;

//                 System.out.println("index for key is :" + binarySearch(numbers,key));
//         }
// }


//reverse of arrays//
// public class arrays{
//         public static void reverse(int numbers[]){
//                 int first = 0, last = numbers.length-1;
//                 while(first < last){
//                         int temp = numbers[last];
//                         numbers[last] = numbers[first];
//                         numbers[first]= temp;

//                         first++;
//                         last--;
//                 }
//         }
//         public static void main(String args[]){
//                         int numbers[]= {2,4,6,8,10};

//                         reverse(numbers);
//                         for(int i=0;i<numbers.length;i++){
//                                 System.out.print(numbers[i]+" ");
//                         }
//                         System.out.println();
//                 }
// }

// /// pairs of arrays///
// public class array{
//         public static void printPairs(int numbers[]){
//                 int tp = 0;
//                 for(int i=0;i<numbers.length;i++){
//                         int curr = numbers[i];
//                         for(int j=i+1;j<numbers.length;j++){
//                                 System.out.print("("+curr+","+numbers[j]+")");
//                                 tp++;
//                         }
//                         System.out.println();
//                 }
//                 System.out.println("total pair ="+tp);
//         }
//         public static void main(String args[]){
//                 int numbers[]={2,4,6,8,10};
//                 printPairs(numbers);
//         }
// }

// print subarrays//
// public class arrays{
//         public static void printSubarrays(int numbers[]){
//                 int ts = 0;
//                 for(int i=0;i<numbers.length;i++){
//                         int start = i;
//                         for(int j=i;j<numbers.length;j++){
//                                 int end =j;
//                                 for (int k=start;k<=end;k++){
//                                         System.out.print(numbers[k]+" ");
//                                 }
//                                 ts++;
//                                 System.out.println();
//                         }
//                         System.out.println();
//                 }
//                 System.out.println("total subarrays = "+ts);
//         }
//         public static void main(String args[]){
//                 int numbers[]={2,4,6,8,10};
//                 printSubarrays(numbers);
//         }
// }

//subarrays sum//
// public class arrays{
//         public static void printSubarrays(int numbers[]){
//                 int currSum = 0;
//                 int maxSum = Integer.MIN_VALUE;

//                 for(int i=0;i<numbers.length;i++){
//                         int start = i;
//                         for(int j=i;j<numbers.length;j++){
//                                 int end =j;
//                                 currSum =0;
//                                 for (int k=start;k<=end;k++){
//                                         // System.out.print(numbers[k]+" ");
//                                         currSum += numbers[k];
//                                 }
//                                 System.out.println(currSum);
//                                 if(maxSum<currSum);
//                         }
//                 }
//         }
//         public static void main(String args[]){
//                 int numbers[]={1,-2,6,-1,3};
//                 printSubarrays(numbers);
//         }
// }


//prefixSum//
// public class arrays{
//         public static void maxSubarraysSum(int numbers[]){
//                 int currSum = 0;
//                 int maxSum = Integer.MIN_VALUE;
//                 int prefix[] =new int[numbers.length];

//                 prefix[0] = numbers[0];
//                 for(int i=1;i<prefix.length;i++){
//                         prefix[i] = prefix[i-1] + numbers[i];
//                 }

//                 for(int i=0;i<numbers.length;i++){
//                         int start = i;
//                         for(int j=i;j<numbers.length;j++){
//                                 int end =j;
                                
//                                 currSum = start == 0? prefix[end]:prefix[end]-prefix[start-1];

//                                 if(maxSum < currSum){
//                                         maxSum = currSum;
//                                 }
//                         }
//                 }
//                 System.out.println("max sum ="+maxSum);
//         }
//         public static void main(String args[]){
//                 int numbers[]={1,-2,6,-1,3};
//                 maxSubarraysSum(numbers);
//         }
// }


//kadane's//
// public class arrays{
//         public static void kadanes(int numbers[]){
//                 int ms = Integer.MIN_VALUE;
//                 int cs = 0;
//                 for(int i=0;i<numbers.length;i++){
//                         cs = cs+numbers[i];
//                         if(cs < 0){
//                                 cs = 0;
//                         }
//                         ms = Math.max(cs, ms);
//                 }
//                 System.out.println("our max subarray sum is :"+ms);
//         }
// public static void main(String args[]){
//         int numbers[]={-2,-3,4,-1,-2,1,5,-3};
//         kadanes(numbers);
//         }
// }


///trapping rainwater///
// import java.util.*;
// public class arrays{
//         public static int trappedRainwate(int height[]){
//                 int n = height.length;
//                 //calculate left max boundary
//                 int leftmax[]=new int[n];
//                 leftmax[0]= height[0];
//                 for(int i=1 ;i<n; i++){
//                         leftmax[i]=Math.max(height[i],leftmax[i-1]);
//                 }
//                 //calculate right max boundary
//                 int rightmax[]=new int[n];
//                 rightmax[n-1] = height [n-1];
//                 for(int i=height.length-2;i>=0;i--){
//                         rightmax[i]=Math.max(height[i],rightmax[i+1]);
//                 }
//                 //loop
//                 int trappwater = 0;
//                 for(int i=0;i<n;i++){
//                 //waterLevel = min(leftmax bound,rightmax bound)
//                         int waterLevel = Math.min(leftmax[i],rightmax[i]);
//                 //trapped water  = waterLevel - height[i]
//                         trappwater += waterLevel - height[i];
//                 }
//                 return trappwater;
//         }        

//         public static void main(String args[]){
//                 int height[]={4,2,0,6,3,2,5};
//                 System.out.println(trappedRainwate(height));
//         }
// }


//sell stock//
import java.util.*;
public class arrays{

        public static int buyAndSellStoks(int prices[]){
                int buyPrice = Integer.MAX_VALUE;//track lowest buying price
                int maxProfit = 0;

                for(int i=0;i<prices.length;i++){
                        if(buyPrice<prices[i]){////profit
                                int profit = prices[i]-buyPrice;////today's profit
                                maxProfit = Math.max(maxProfit,profit);
                        }else{
                                buyPrice=prices[i];
                        }
                        
                }
                return maxProfit;
        }

        public static void main(String args[]){
                int prices[]={7,1,5,3,6,4};
                System.out.println(buyAndSellStoks(prices));
        }
}