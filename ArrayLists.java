// import java.util.ArrayList;
// public class ArrayLists {
//     public static void main(String args[]){
//         //Java collection Framwork
//         ArrayList<Integer>list = new ArrayList<>();
//         ArrayList<String>list2 = new ArrayLabout:blank#blockedist<>();
//         ArrayList<Boolean>list3 = new ArrayList<>();

//         //Add Operation - O(1)
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(3,7);  //O(n)
//         System.out.println(list);

//         //Get Operation - O(1)
//         int element = list.get(2);
//         System.out.println(element);

//         //Remove Operation
//         list.remove(2);
//         System.out.println(list);

//         //Set element at index
//         list.set(1,10);
//         System.out.println(list);

//         //Contains
//         System.out.println(list.contains(1));
//         System.out.println(list.contains(11));
//     }
// }


//Size of ArrayList
// import java.util.ArrayList;
// public class ArrayLists {
//     public static void main(String args[]){
//         ArrayList<Integer>list = new ArrayList<>();
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(5);
//         System.out.println(list.size());

//         // for(int i=0;i<list.size();i++){
//         //     System.out.print(list.get(i)+" ");
//         // }
//         for(int i=list.size()-1; i>=0 ;i--){
//             System.out.print(list.get(i)+" ");
//         }
//     }
// }

//Find Maximum in arrayList
// import java.util.ArrayList;
// public class ArrayLists {
//     public static void main(String args[]){
//         ArrayList<Integer>list = new ArrayList<>();
//         list.add(9);
//         list.add(4);
//         list.add(2);
//         list.add(8);
//         list.add(7);
//         //O(n)
//         int max = Integer.MIN_VALUE;
//         for(int i=0;i<list.size();i++){
//             // if(max <list.get(i)){
//             //     max = list.get(i);
//             // }
//             max = Math.max(max,list.get(i));
//         }
//         System.out.println(max);
//     }
// }

////Swap 2 Numbers
// import java.util.ArrayList;
// public class ArrayLists {
//     public static void swap(ArrayList<Integer>list,int idx1,int idx2){
//         int temp = list.get(idx1);
//         list.set(idx1,list.get(idx2));
//         list.set(idx2,temp);
//     }
//     public static void main(String args[]){
//         ArrayList<Integer>list = new ArrayList<>();
//         list.add(9);
//         list.add(4);
//         list.add(2);
//         list.add(8);
//         list.add(7);
        
//         int idx1 = 1, idx2 = 3;
//         System.out.println(list);
//         swap(list,idx1,idx2);
//         System.out.println(list);
//     }
// }

//Sorting an ArrayList
// import java.util.ArrayList;
// import java.util.Collections;
// public class ArrayLists {
//     public static void main(String args[]){
//         ArrayList<Integer>list = new ArrayList<>();
//         list.add(9);
//         list.add(4);
//         list.add(2);
//         list.add(8);
//         list.add(7);
        
//         System.out.println(list);
//         Collections.sort(list);//ascending
//         System.out.println(list);

//         //Descending
//         Collections.sort(list,Collections.reverseOrder());
//         System.out.println(list);
//     }
// }

//Multi - Dimentional ArrayList
// public class ArrayLists {
//     public static void main(String args[]){
//         ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
//         ArrayList<Integer> list = new ArrayList<>();
//         list.add(1); list.add(2);
//         mainList.add(list);

//         ArrayList<Integer> list2 = new ArrayList<>();
//         list2.add(3); list2.add(4);
//         mainList.add(list2);

//         for(int i=0; i<mainList.size();i++){
//             ArrayList<Integer> currList = mainList.get(i);
//             for(int j=0;j<currList.size();j++){
//                 System.out.print(currList.get(j)+" ");
//             }
//             System.out.println();
//         }
//     }
// }


// public class ArrayLists {
//     public static void main(String args[]){
//          ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
//          ArrayList<Integer>list1 = new ArrayList<>();
//          ArrayList<Integer>list2 = new ArrayList<>();
//          ArrayList<Integer>list3 = new ArrayList<>();

//          for(int i=1;i<=5;i++){
//             list1.add(i*1);
//             list2.add(i*2);
//             list3.add(i*3);
//          }
//          mainList.add(list1);
//          mainList.add(list2);
//          mainList.add(list3);
//          list2.remove(3);
//          list2.remove(2);

//          System.out.println(mainList);

//          for(int i=0;i<mainList.size();i++){
//             ArrayList<Integer> currList = mainList.get(i);
//             for(int j=0;j<currList.size();j++){
//                 System.out.print(currList.get(j)+" ");
//             }
//             System.out.println();
//          }
//     }
// }

// import java.util.ArrayList;

// /Container with Most Water//
// For given n lines on x-axis, use 2 lines to form a container such
// that it holds maximum water.

// Brute Force Approach - O(n^2)
// public class ArrayLists {
//     public static int storeWater(ArrayList<Integer>height){
//         int maxWater = 0;
//         for(int i=0;i<height.size();i++){
//             for(int j=i+1;j<height.size();j++){
//                 int ht = Math.min(height.get(i),height.get(j));
//                 int width = j-i;
//                 int currWater = ht * width;
//                 maxWater = Math.max(maxWater,currWater);
//             }
//         }
//         return maxWater;
//     }
//     public static void main(String args[]){
//         ArrayList<Integer> height = new ArrayList<>();
//         height.add(1);
//         height.add(8);
//         height.add(2);
//         height.add(6);
//         height.add(5);
//         height.add(4);
//         height.add(8);
//         height.add(3);
//         height.add(7);

//         System.out.println(storeWater(height));
//     }
// }

// 2 Pointer Approach
// public class ArrayLists {
//     public static int storeWater(ArrayList<Integer> height){
//         int maxWater = 0;
//         int lp = 0;
//         int rp = height.size()-1;
//         while(lp<rp){
//             //calculate water area
//             int ht = Math.min(height.get(lp),height.get(rp));
//             int width = rp-lp;
//             int currWater = ht * width;
//             maxWater = Math.max(maxWater,currWater);

//             //update pointer
//             if(height.get(lp)< height.get(rp)){
//                 lp++;
//             }else{
//                 rp--;
//             }
//         }
//         return maxWater;
//     }
//     public static void main(String args[]){
//         ArrayList<Integer> height = new ArrayList<>();
//         height.add(1);
//         height.add(8);
//         height.add(2);
//         height.add(6);
//         height.add(5);
//         height.add(4);
//         height.add(8);
//         height.add(3);
//         height.add(7);

//         System.out.println(storeWater(height));
//     }
// }


// Pair Sum -1 (Brute Force) - O(n^2)
// Find if any pair in a Sorted ArrayList has a target sum.

// public class ArrayLists {
//     public static boolean pairSum1(ArrayList<Integer>list,int target){
//         for(int i= 0;i<list.size();i++){
//             for(int j=i+1;j<list.size();j++){
//                 if(list.get(i)+list.get(j) == target){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         ArrayList<Integer>list = new ArrayList<>();
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(5);
//         list.add(6);

//         int target = 5;
//         System.out.println(pairSum1(list, target));
//     }
// }

// Pair Sum - 2 pointer Approach - O(n)
// public class ArrayLists {
//     public static boolean pairSum1(ArrayList<Integer>list,int target){
//         int lp = 0;
//         int rp = list.size()-1;

//         while(lp != rp){
//             //case-1
//             if(list.get(lp)+list.get(rp) == target){
//                 return true;
//             }
//             //case - 2
//             if(list.get(lp)+list.get(rp) < target){
//                 lp++;
//             }
//             //case - 3
//             if(list.get(lp)+list.get(rp) > target){
//                 rp--;
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         ArrayList<Integer>list = new ArrayList<>();
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(5);
//         list.add(6);

//         int target = 5;
//         System.out.println(pairSum1(list, target));
//     }
// }

// Pair Sum -2 (2 pointer approach)
// public class ArrayLists {
//     public static boolean pairSum1(ArrayList<Integer>list,int target){
//         int bp = -1;
//         int n =list.size();
//         for(int i=0;i<list.size();i++){
//             if(list.get(i) > list.get(i+1)){ //breaking point
//                 bp = i;
//                 break;
//             }
//         }
//         int lp = bp+1; //smallest
//         int rp = bp; //largest

//         while(lp != rp){
//             //case1
//             if(list.get(lp) + list.get(rp) == target){
//                 return true;
//             }
//             if(list.get(lp) + list.get(rp) < target){
//                 lp = (lp+1)%n;
//             }else{
//                 rp = (n+rp-1)% n;
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         ArrayList<Integer>list = new ArrayList<>();
//         list.add(11);
//         list.add(15);
//         list.add(6);
//         list.add(8);
//         list.add(9);
//         list.add(10);

//         int target = 16;
//         System.out.println(pairSum1(list, target));
//     }
// }

// ArrayLists Practice Question
// Q1
// public class ArrayLists {
//     public static boolean printIorD(ArrayList<Integer>nums){
//         boolean inc = true;
//         boolean dec = false;
//         for(int i=0;i<nums.size()-1;i++){
//             if(nums.get(i)> nums.get(i+1))
//                 inc = false;
//             if(nums.get(i)<nums.get(i+1))
//                 dec = false;
//         }
//         return inc ||dec;
//     }
//         public static void main(String args[]){
//            ArrayList<Integer>nums = new ArrayList<>();
//            nums.add(6);
//            nums.add(5);
//            nums.add(4);
//            nums.add(4);
//            System.out.println(printIorD(nums));
//         }
// }

// //Q2
// import java.util.*;
// public class ArrayLists {
//     public static ArrayList<Integer> lonely(ArrayList<Integer>nums){
//         Collections.sort(nums);
//         ArrayList<Integer>list = new ArrayList<>();
//         for(int i=1;i<nums.size()-1;i++){
//             if(nums.get(i-1)+1<nums.get(i) && nums.get(i)+1<nums.get(i+1)){
//                 list.add(nums.get(i));
//             }
                
//         }
//         if(nums.size() == 1){
//             list.add(nums.get(0));
//         }
//         if(nums.size()>1){
//             if(nums.get(0)+1<nums.get(1)){
//                 list.add(nums.get(0));
//             }
//             if(nums.get(nums.size()-2) +1 < nums.get(nums.size()-1)){
//                 list.add(nums.get(nums.size()-1));
//             }
//         }
//         return list;
//     }
    
//     public static void main(String args[]){
        // ArrayList<Integer>nums = new ArrayList<>();
        // nums.add(10);
        // nums.add(6);
        // nums.add(5);
        // nums.add(8);

//         System.out.println(lonely(nums));
//     }
// }

//Q3
// public class ArrayLists {
//     public static int mostFrequennt(ArrayList<Integer>nums,int key){
//         int result[]=new int[1000];
//         for(int i=0;i<nums.size()-1;i++){
//             if(nums.get(i) == key){
//                 result[nums.get(i+1)-1]++;
//             }
//         }
//         int max = Integer.MIN_VALUE;
//         int ans = 0;
//         for(int i=0;i<1000;i++){
//             if(result[i]>max){
//                 max=result[i];
//                 ans=i+1;
//             }
//         }
//         return ans;
//     }
//     public static void main(String args[]){
//         ArrayList<Integer>nums = new ArrayList<>();
//         nums.add(1);
//         nums.add(100);
//         nums.add(200);
//         nums.add(1);
//         nums.add(100);
//         int key = 1;
//         System.out.println(mostFrequennt(nums, key));

//     }
// }
  