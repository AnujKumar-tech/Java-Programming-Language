// // //bubble sort//
// import java.util.*;
// public class sorting{
//     public static void bubbleSort(int arr[]){
//         for(int turn=0;turn<arr.length-1;turn++){
//             for(int j=0;j<arr.length-1-turn;j++){
//                 if(arr[j]>arr[j+1]){
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }
//             }   
//         }
//     }
//     public static void printArr(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();  
//     }
//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
//         bubbleSort(arr);
//         printArr(arr);
//     }
// }

//optimized
// import java.util.*;
// public class sorting{
//     public static void bubbleSort(int arr[]){
//         for(int turn=0;turn<arr.length-1;turn++){
//             boolean swapped = false;
//             for(int j=0;j<arr.length-1-turn;j++){
//                 if(arr[j]>arr[j+1]){
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                     swapped = true;
//                 }
//             }
//             if(swapped == false){
//                 break;
//             }       
//         }
//     }
//     public static void printArr(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();  
//     }
//     public static void main(String args[]){
//         int arr[]={1,2,3,4,5};
//         bubbleSort(arr);
//         printArr(arr);
//     }
// }



// //selection sort//
// import java.util.*;
// public class sorting{
    

//     public static void selectionSort(int arr[]){
//         for(int i=0;i<arr.length-1;i++){
//             int minPos = i;
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[minPos]>arr[j]){
//                     minPos = j;
//                 }
//             }
//             int temp = arr[minPos];
//             arr[minPos]=arr[i];
//             arr[i] = temp;
//         }
        
//     }
//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
//         selectionSort(arr);
//         printArr(arr);
//     }
//     public static void printArr(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();  
//     }
// }

//insertion sort//
// import java.util.*;
// public class sorting{

//     public static void insertionSort(int arr[]){
//         for(int i=1; i<arr.length; i++){
//             int curr = arr[i];
//             int prev = i-1;
//             while(prev >= 0 && arr[prev] > curr){
//                 arr[prev+1] = arr[prev];
//                 prev--;
//             }
//             arr[prev+1] = curr;
//         }
//     }
//     public static void printArr(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();  
//     }


//     public static void main(String args[]){
//         int arr[]={5,4,1,3,2};
//         insertionSort(arr);
//         printArr(arr);
//     }
// }


//inbuilt sorting//
import java.util.Arrays;
public class sorting{

    public static void insertionSort(int arr[]){
        for(int i=1; i<arr.length; i++){
            int curr = arr[i];
            int prev = i-1;
            while(prev >= 0 && arr[prev] > curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;
        }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();  
    }


    public static void main(String args[]){
        int arr[]={5,4,1,3,2};
        // insertionSort(arr);
        Arrays.sort(arr,0,3);
        printArr(arr);
    }
}

//to reverse the array//
// import java.util.Arrays;
// public class sorting{

//     public static void insertionSort(Integer arr[]){
//         for(Integer i=1; i<arr.length; i++){
//             Integer curr = arr[i];
//             Integer prev = i-1;
//             while(prev >= 0 && arr[prev] > curr){
//                 arr[prev+1] = arr[prev];
//                 prev--;
//             }
//             arr[prev+1] = curr;
//         }
//     }
    // public static void printArr(Integer arr[]){
    //     for(Integer i=0;i<arr.length;i++){
    //         System.out.print(arr[i]+" ");
    //     }
    //     System.out.println();  
    // }


//     public static void main(String args[]){
//         Integer arr[]={5,4,1,3,2};
//         // insertionSort(arr);
//         Arrays.sort(arr,0,3, Collections.reverseOrder());
//         printArr(arr);
//     }
// }
 

//counting sort//
//  import java.util.Arrays;
//  public class sorting{

//     public static void countingSort(int arr[]){
//         int largest = Integer.MIN_VALUE;
//         for(int i=0; i<arr.length;i++){
//             largest = Math.max(largest,arr[i]);
//         }
//         int count[]=new int[largest+1];
//         for(int i=0;i<arr.length;i++){
//             count[arr[i]]++;
//         }
//         int j = 0;
//         for(int i=0; i<count.length;i++){
//             while(count[i]>0){
//                 arr[j]=i;
//                 j++;
//                 count[i]--;
//             }
//         }
//     }
//     public static void printArr(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();  
//     }

//     public static void main(String args[]){
//         int arr[]={1,4,6,1,2,4,7,9,4};
//         countingSort(arr);
//         printArr(arr);
//     }
//  }