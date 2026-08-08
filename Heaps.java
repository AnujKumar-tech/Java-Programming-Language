// //printing the priority element

// import java.util.PriorityQueue;
// public class Heaps {
//     public static void main(String args[]){
//         PriorityQueue<Integer> pq = new PriorityQueue<>();

//         pq.add(3);  //0(logn)
//         pq.add(4);
//         pq.add(1);
//         pq.add(7);

//         while(!pq.isEmpty()){
//             System.out.println(pq.peek()); //0(1)
//             pq.remove(); // 0(logn)
//         }
//     }
// }


//printing the priority element in reverse order

// import java.util.Comparator;
// import java.util.PriorityQueue;
// public class Heaps {
//     public static void main(String args[]){
//         PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

//         pq.add(3);  //0(logn)
//         pq.add(4);
//         pq.add(1);
//         pq.add(7);

//         while(!pq.isEmpty()){
//             System.out.println(pq.peek()); //0(1)
//             pq.remove(); // 0(logn)
//         }
//     }
// }


//priority Queue for Objects

// import java.util.Comparator;
// import java.util.PriorityQueue;
// public class Heaps {
//     static class Student implements Comparable<Student> {//overriding
//         String name;
//         int rank;
    
//         public Student(String name, int rank){
//             this.name = name;
//             this.rank = rank;
//         }
//         @Override
//         public int compareTo(Student s2){
//             return this.rank - s2.rank;
//         }
        
//     }
//     public static void main(String args[]){
//         PriorityQueue<Student> pq = new PriorityQueue<>();

//         pq.add(new Student("A",4));  //0(logn)
//         pq.add(new Student("B", 5));
//         pq.add(new Student("C", 2));
//         pq.add(new Student("D", 12));

//         while(!pq.isEmpty()){
//             System.out.println(pq.peek().name +" ->"+pq.peek().rank); //0(1)
//             pq.remove(); // 0(logn)
//         }
//     }
// }


///Insert in Heap
// import java.util.*;
// public class Heaps {
//     static class Heap {
//         ArrayList<Integer> arr = new ArrayList<>();
        
//         public void add(int data){
//             //add at last idx
//             arr.add(data);

//             int x = arr.size()-1; // x is child index
//             int parent = (x -1)/2; //parent index

//             while(arr.get(x) < arr.get(parent)){ //O(logn)
//                 //swap
//                 int temp = arr.get(x);
//                 arr.set(x, arr.get(parent));
//                 arr.set(parent,temp);

//                 x = parent;
//                 parent = (x -1)/2;
//             }
//         }
//         //get the min heap
//         public int peek(){
//             return arr.get(0);
//         }
//         //remove from heap
//         private void heapify(int i){
//             int left = 2*i+1;
//             int right = 2*i+2;
//             int minIdx = i;

//             if(left < arr.size() && arr.get(minIdx) > arr.get(left)){
//                 minIdx = left;
//             }
//             if(right < arr.size() && arr.get(minIdx) > arr.get(right)){
//                 minIdx = right;
//             }
//             if(minIdx != i){
//                 //swap
//                 int temp = arr.get(i);
//                 arr.set(i, arr.get(minIdx));
//                 arr.set(minIdx,temp);

//                 heapify(minIdx);
//             }
//         }

//         public int remove(){
//             int data = arr.get(0);

//             //step1 -> swap first & last
//             int temp = arr.get(0);
//             arr.set(0, arr.get(arr.size()-1));
//             arr.set(arr.size()-1, temp);

//             //step2 -> delete last
//             arr.remove(arr.size()-1);

//             //step3 -> heapify
//             heapify(0);
//             return data;

//         }
//         public boolean isEmpty(){
//             return arr.size() == 0;
//         }
//     }
//     public static void main(String[] args) {
//         Heap h = new Heap();
//         h.add(3);
//         h.add(4);
//         h.add(1);
//         h.add(5);

//         while(!h.isEmpty()){
//             System.out.println(h.peek());
//             h.remove();
//         }
//     }
// }


//Heap Sort
import java.util.*;
public class Heaps {
    public static void heapify(int arr[], int i, int size){
        int left = 2*i+1;
        int right = 2*i+2;
        int maxIdx = i;

        if(left < size && arr[left] > arr[maxIdx]){
            maxIdx = left;
        }
        if(right < size && arr[right] > arr[maxIdx]){
            maxIdx = right;
        }
        if(maxIdx != i){
            //swap
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;

            heapify(arr, maxIdx,size);
        }
    }
    public static void heapSort(int arr[]){
        //step1 - build maxHeap
        int n = arr.length;
        for(int i=n/2; i>=0; i--){
            heapify(arr,i,n);
        }
        //step2 - push largest at end
        for(int i=n-1; i>0; i--){
            //swap (largest-first with last)
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr,0,i);
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,4,5,3};
        heapSort(arr);

        //print
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}