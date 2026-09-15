//1//
// public class arraysPractice{

//     public static boolean duplicate(int nums[]){
//         for(int i=0;i<nums.length-1;i++){
//             for(int j=i+1;j<nums.length;j++){
//                 if(nums[i] == nums[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }

//     public static void main(String args[]){
//         int nums[]={1,2,3,1};
//         System.out.println(duplicate( nums));
//     }
// }


//3//
// import java.util.*;
// public class arraysPractice{

//         public static int buyAndSellStoks(int prices[]){
//                 int buyPrice = Integer.MAX_VALUE;
//                 int maxProfit = 0;

//                 for(int i=0;i<prices.length;i++){
//                         if(buyPrice<prices[i]){
//                                 int profit = prices[i]-buyPrice;
//                                 maxProfit = Math.max(maxProfit,profit);
//                         }else{
//                                 buyPrice=prices[i];
//                         }
                        
//                 }
//                 return maxProfit;
//         }

//         public static void main(String args[]){
//                 int prices[]={7,1,5,3,6,4};
//                 System.out.println(buyAndSellStoks(prices));
//         }
// }


// 4//

// public class arraysPractice {
//     public static int getLargest(int nums[]){
//         int largest = Integer.MIN_VALUE;

//         for(int num : nums){
//             if(largest < num){
//                 largest = num;
//             }
//         }
//         return largest;
//     }
//     public static void main(String[] args) {
//         int nums[] = {2,7,22,56,91,35,45};
//         System.out.println(getLargest(nums));
//     }
// }

// public class arraysPractice {
//     public static int binarySearch(int nums[],int key){
//         int start = 0, end = nums.length-1;
//         while(start <= end){
//             int mid = start+(end-start)/2;
//             if(nums[mid] == key){
//                 return mid;
//             }
//             if(nums[mid] < key){
//                 start = mid+1;
//             }else{
//                 end = mid-1;
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int nums[]={1,2,3,4,5,6,7,8,9};
//         int key = 7;

//         System.out.println(binarySearch(nums, key));
//     }
// }


public class arraysPractice {
    public static int kadanes(int nums[]){
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for(int num : nums){
            cs = cs + num;
            if(cs < 0){
                cs = 0;
            }
            ms = Math.max(cs,ms);
        }
        System.out.println(ms);
        return ms;
    }
    public static void main(String[] args) {
        int nums[]={-2,-3,4,-1,-2,1,5,-3};
        kadanes(nums);
    }
}