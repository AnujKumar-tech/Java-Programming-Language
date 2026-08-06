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
import java.util.*;
public class Heaps {
    static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();
        
        public void add(int data){
            //add at last idx
            arr.add(data);

            int x = arr.size()-1; // x is child index
            int parent = (x -1)/2; //parent index

            while(arr.get(x) < arr.get(parent)){ //O(logn)
                //swap
                int temp = arr.get(x);
                arr.set(x, arr.get(parent));
                arr.set(par,temp);
            }
        }
        //get the min heap
        public int peek(){
            return arr.get(0);
        }
        //remove from heap
        private void heapify(int i){
            int left = 2*i+1;
            int right = 2*i+2;
            int minIdx = i;
        }

        public int remove(){
            int data = arr.get(0);

            //step1 -> swap first & last
            int temp = arr.get(0);
            arr.set(0, arr.size()-1);
            arr.set(arr.size()-1, temp);

            //step2 -> delete last
            arr.remove(arr.size()-01);

            //step3 -> heapify

        }
    }
    public static void main(String[] args) {
        
    }
}