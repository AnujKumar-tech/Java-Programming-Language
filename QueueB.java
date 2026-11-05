//Queues using Arrays

// public class QueueB {
//     static class Queue {
//         static int arr[];
//         static int size;
//         static int rear;

//         Queue(int n) {
//             arr = new int[n];
//             size = n;
//             rear = -1;
//         }

//         public static boolean isEmpty() {
//             return rear == -1;
//         }

//         // add
//         public static void add(int data) {
//             if (rear == size - 1) {
//                 System.out.println("queue is full");
//                 return;
//             }
//             rear = rear + 1;
//             arr[rear] = data;
//         }

//         // //remove
//         public static int remove() {
//             if (isEmpty()) {
//                 System.out.println("empty queue");
//                 return -1;
//             }
//             int front = arr[0];
//             for (int i = 0; i < rear; i++) {
//                 arr[i] = arr[i + 1];
//             }
//             rear = rear - 1;
//             return front;
//         }

//         // peek
//         public static int peek() {
//             if (isEmpty()) {
//                 System.out.println("empty queue");
//                 return -1;
//             }
//             return arr[0];
//         }
//     }

//     public static void main(String[] args) {
//         Queue q = new Queue(5);
//         q.add(1);
//         q.add(2);
//         q.add(3);

//         while (!q.isEmpty()) {
//             System.out.println(q.peek());
//             q.remove();
//         }

//     }}

// Circular Queue
//     using Arraya

//     public class QueueB {
//         static class Queue {
//             static int arr[];
//             static int size;
//             static int rear;
//             static int front;

//             Queue(int n) {
//                 arr = new int[n];
//                 size = n;
//                 rear = -1;
//                 front = -1;
//             }

//             public static boolean isEmpty() {
//                 return rear == -1 && front == -1;
//             }

//             public static boolean isFull() {
//                 return (rear + 1) % size == front;
//             }

//             // add
//             public static void add(int data) {
//                 if (isFull()) {
//                     System.out.println("queue is full");
//                     return;
//                 }

//                 // add 1st element
//                 if (front == -1) {
//                     front = 0;
//                 }

//                 rear = (rear + 1) % size;
//                 arr[rear] = data;
//             }

//             // remove
//             public static int remove() {
//                 if (isEmpty()) {
//                     System.out.println("empty queue");
//                     return -1;
//                 }

//                 int result = arr[front];
//                 front = (front + 1) % size;
//                 // last el delete
//                 if (rear == front) {
//                     rear = front = -1;
//                 } else {
//                     front = (front + 1) % size;
//                 }
//                 return result;
//             }

//             // peek
//             public static int peek() {
//                 if (isEmpty()) {
//                     System.out.println("empty queue");
//                     return -1;
//                 }
//                 return arr[front];
//             }
//         }

//         public static void main(String[] args) {
//             Queue q = new Queue(3);
//             q.add(1);
//             q.add(2);
//             q.add(3);
//             System.out.println(q.remove());
//             q.add(4);
//             System.out.println(q.remove());
//             q.add(5);

//             while (!q.isEmpty()) {
//                 System.out.println(q.peek());
//                 q.remove();
//             }

//         }
//     }
    
//     // Queue using LL

//     public class QueueB {
//         static class Node {
//             int data;
//             Node next;

//             Node(int data) {
//                 this.data = data;
//                 this.next = null;
//             }
//         }

//         static class Queue {
//             static Node head = null;
//             static Node tail = null;

//             public static boolean isEmpty() {
//                 return head == null && tail == null;
//             }

//             // add
//             public static void add(int data) {
//                 Node newNode = new Node(data);
//                 if (head == null) {
//                     head = tail = newNode;
//                     return;
//                 }
//                 tail.next = newNode;
//                 tail = newNode;
//             }

//             // remove
//             public static int remove() {
//                 if (isEmpty()) {
//                     System.out.println("empty queue");
//                     return -1;
//                 }
//                 int front = head.data;
//                 // single element
//                 if (tail == head) {
//                     tail = head = null;
//                 } else {
//                     head = head.next;
//                 }
//                 return front;
//             }

//             // peek
//             public static int peek() {
//                 if (isEmpty()) {
//                     System.out.println("empty queue");
//                     return -1;
//                 }
//                 return head.data;
//             }
//         }

//         public static void main(String[] args) {
//             Queue q = new Queue();
//             q.add(1);
//             q.add(2);
//             q.add(3);

//             while (!q.isEmpty()) {
//                 System.out.println(q.peek());
//                 q.remove();
//             }
//         }
// }

// // Queue using
// // JCF

// import java.util.*;
// import java.util.LinkedList;

// public class QueueB {
//     public static void main(String[] args) {
//         // Queue q = new Queue();
//         Queue<Integer> q = new LinkedList<>();
//         // Queue<Integer> q = new ArrayDeque<>();
//         q.add(1);
//         q.add(2);
//         q.add(3);

//         while (!q.isEmpty()) {
//             System.out.println(q.peek());
//             q.remove();
//         }

//     }
// }

// Queue using
// Two
// Stacks
// import java.util.*;

// public class QueueB {
//     static class Queue {
//         static Stack<Integer> s1 = new Stack<>();
//         static Stack<Integer> s2 = new Stack<>();

//         public static boolean isEmpty(){
//             return s1.isEmpty();
//         }
//         //add
//         public static void add(int data){
//             while(!s1.isEmpty()){
//                 s2.push(s1.pop());
//             }
//             s1.push(data);

//             while(!s2.isEmpty()){
//                 s1.push(s2.pop());
//             }
//         }
//         //remove
//         public static int remove(){
//             if(isEmpty()){
//                 System.out.println("queue empty");
//                 return -1;
//             }
//             return s1.pop();
//         }
//         //peek
//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("queue empty");
//                 return -1;
//             }
//             return s1.peek();
//         }
        
//     }
//     public static void main(String[] args) {
//         Queue q = new Queue();
//         q.add(1);
//         q.add(2);
//         q.add(3);

//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }
//     }
// }


// Stack using 2 queues
import java.util.*;
import java.util.LinkedList;

public class QueueB {
    static class Stack {
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        public static void push(int data) {
            if (!q1.isEmpty()) {
                q1.add(data);
            } else {
                q2.add(data);
            }
        }

        public static int pop() {
            if (isEmpty()) {
                System.out.println("empty stack");
                return -1;
            }
            int top = -1;

            // case 1
            if (!q1.isEmpty()) {
                while (!q1.isEmpty()) {
                    top = q1.remove();
                    if (q1.isEmpty()) {
                        break;
                    }
                    q2.add(top);
                }
            } else {// case 2
                while (!q2.isEmpty()) {
                    top = q2.remove();
                    if (q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }
            return top;
        }

        public static int peek() {
            if (isEmpty()) {
                System.out.println("empty stack");
                return -1;
            }
            int top = -1;

            // case 1
            if (!q1.isEmpty()) {
                while (!q1.isEmpty()) {
                    top = q1.remove();
                    q2.add(top);
                }
            } else {// case 2
                while (!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }
            return top;
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}

// Q-First Non-
// Repeating
// Letter
// import java.util.*;
// import java.util.LinkedList;

// public class QueueB {
//     public static void printNonRepeating(String str) {
//         int freq[] = new int[26];
//         Queue<Character> q = new LinkedList<>();

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             q.add(ch);
//             freq[ch - 'a']++;
//             while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
//                 q.remove();
//             }
//             if (q.isEmpty()) {
//                 System.out.print(-1 + " ");
//             } else {
//                 System.out.print(q.peek() + " ");
//             }
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         String str = "aabccxb";
//         printNonRepeating(str);
//     }
// }

// Q-Interleave 2

// Halves of

// a Queue(evem length)
// import java.util.*;
// import java.util.LinkedList;

// public class QueueB {
//     public static void interLeave(Queue<Integer>q){
//         Queue<Integer> firstHalf = new LinkedList<>();
//         int size = q.size();

//         for(int i=0;i<size/2;i++){
//             firstHalf.add(q.remove());
//         }
//         while (!firstHalf.isEmpty()) {
//             q.add(firstHalf.remove());
//             q.add(q.remove());
//         }
//     }

//     public static void main(String[] args) {
//          Queue<Integer> q = new LinkedList<>();
//          q.add(1);
//          q.add(2);
//          q.add(3);
//          q.add(4);
//          q.add(5);
//          q.add(6);
//          q.add(7);
//          q.add(8);
//          q.add(9);
//          q.add(10);

//         interLeave(q);
//         while (!q.isEmpty()) {
//             System.out.print(q.remove()+" ");
//         }
//         System.out.println();
//     }
// }


// Q-Queue Reversal
// import java.util.*;
// import java.util.LinkedList;

// public class QueueB {
//     public static void printReverse(Queue<Integer> q) {
//         Stack<Integer> s = new Stack<>();
//         int size = q.size();
//         for (int i = 0; i < size; i++) {
//             s.push(q.remove());
//         }
//         while (!s.isEmpty()) {
//             q.add(s.pop());
//         }
//     }

//     public static void main(String[] args) {
//         Queue<Integer> q = new LinkedList<>();
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.add(4);
//         q.add(5);

//         printReverse(q);
//         while (!q.isEmpty()) {
//             System.out.print(q.remove() + " ");
//         }
//         System.out.println();
//     }
// }

// Deque(Double Ended Queue
// )
// import java.util.*;
// import java.util.LinkedList;

// public class QueueB {

//     public static void main(String[] args) {
//         Deque<Integer> deque = new LinkedList<>();
//         deque.addFirst(1);
//         deque.addFirst(2);
//         deque.addLast(3);
//         deque.addLast(4);
//         System.out.println(deque);
//         // deque.removeFirst();
//         deque.removeLast();
//         System.out.println(deque);

//         System.out.println("first el = " + deque.getFirst());
//         System.out.println("last el=" + deque.getLast());

//     }
// }

// Stack&

// Queue using
// Deque
// Implement
// Stack using
// Deque
// import java.util.*;
// import java.util.LinkedList;

// public class QueueB {
//     static class Stack {

//         Deque<Integer> deque = new LinkedList<>();

//         public void push(int data) {
//             deque.addLast(data);
//         }

//         public int pop() {
//             return deque.removeLast();
//         }

//         public int peek() {
//             return deque.getLast();
//         }

//     }

//     public static void main(String[] args) {
//         Stack s = new Stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         System.out.println("peek=" + s.peek());
//         System.out.println(s.pop());
//         System.out.println(s.pop());
//         System.out.println(s.pop());
//     }
// }

// //Implement Queue using Deque
// import java.util.*;
// import java.util.LinkedList;
// public class QueueB {
// static class Queue {
// Deque<Integer> deque = new LinkedList<>();

// public void add(int data){
// deque.addLast(data);
// }
// public int remove(){
// return deque.removeFirst();
// }
// public int peek(){
// return deque.getFirst();
// }
// }

// public static void main(String[] args) {
// Queue q = new Queue();
// q.add(1);
// q.add(2);
// q.add(3);

// System.out.println("peek="+q.peek());
// System.out.println(q.remove());
// System.out.println(q.remove());
// System.out.println(q.remove());

// }
// }