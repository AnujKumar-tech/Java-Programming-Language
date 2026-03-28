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
