// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }

//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.print();
//         ll.addFirst(2);
//         ll.print();
//         ll.addFirst(1);
//         ll.print();
//         ll.addLast(3);
//         ll.print();
//         ll.addLast(4);
//         ll.print();
//     } 
// }


// Add in the Middle of LL
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public void add(int idx,int data){
//         if(idx == 0){
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         Node temp = head;
//         int i = 0;
//         while(i < idx-1){
//             temp = temp.next;
//             i++;
//         }
//         //i = idx-1; temp ->prev
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(3);
//         ll.addLast(9);
//         ll.add(2,9);

//         ll.print();
//     }
// }


//Size of a Linked List
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public void add(int idx,int data){
//         if(idx == 0){
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;
//         while(i < idx-1){
//             temp = temp.next;
//             i++;
//         }
//         //i = idx-1; temp ->prev
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.add(2,3);

//         ll.print();
//         System.out.println(ll.size);
//     }
// }


//Remove First in LL

// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public void add(int idx,int data){
//         if(idx == 0){
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;
//         while(i < idx-1){
//             temp = temp.next;
//             i++;
//         }
//         //i = idx-1; temp ->prev
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }
//     public int removeFirst(){
//         if(size == 0){
//             System.out.println("ll is empyt");
//             return Integer.MIN_VALUE;
//         }else if(size == 1){
//             int val = head.data;
//             head = tail = null;
//             size = 0;
//             return val;
//         }
//         int val = head.data;
//         head = head.next;
//         size--;
//         return val;
//     }
//     //remove Last in LL
//     public int removeLast(){
//         if(size == 0){
//             System.out.println("ll is empyt");
//             return Integer.MIN_VALUE;
//         }else if(size == 1){
//             int val = head.data;
//             head = tail = null;
//             size = 0;
//             return val;
//         }
//         Node prev = head;
//         for(int i = 0;i<size-2;i++){
//             prev = prev.next;
//         }
//         int val = prev.next.data;//tail.data
//         prev.next = null;
//         tail = prev;
//         size--;
//         return val;
//     }    

//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.add(2,3);

//         ll.print();
//         ll.removeFirst();
//         ll.print();

//         ll.removeLast();
//         ll.print();
//         System.out.println(ll.size);
//     }
// }


///Iterative Search
/// Search for a key in a Linked List. Return the position where it is found.
// If not found, return -1.
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public void add(int idx,int data){
//         if(idx == 0){
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;
//         while(i < idx-1){
//             temp = temp.next;
//             i++;
//         }
//         //i = idx-1; temp ->prev
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }
//     public int itrSearch(int key){//O(n)
//         Node temp = head;
//         int i=0;
//         while(temp!=null){
//             if(temp.data == key){
//                 return i;
//             }
//             temp = temp.next;
//             i++;
//         }
//         return -1;
//     }

//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.add(2,3);

//         System.out.println(ll.itrSearch(3));
//         System.out.println(ll.itrSearch(10));
//     }
// }

//recursive Search
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public void add(int idx,int data){
//         if(idx == 0){
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;
//         while(i < idx-1){
//             temp = temp.next;
//             i++;
//         }
//         //i = idx-1; temp ->prev
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }
   
//     public int helper(Node head , int key){ //O(n)
//         if(head == null){
//             return -1;
//         }
//         if(head.data == key){
//             return 0;
//         }
//         int idx = helper(head.next, key);
//         if(idx == -1){
//             return -1;
//         }
//         return idx+1;
//     }
//     public int recSearch(int key){
//         return helper(head,key);
//     }
//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.add(2,3);

//         System.out.println(ll.recSearch(3));
//         System.out.println(ll.recSearch(10));
//     }
// }


//Reverse a Linked List
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public void add(int idx,int data){
//         if(idx == 0){
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;
//         while(i < idx-1){
//             temp = temp.next;
//             i++;
//         }
//         //i = idx-1; temp ->prev
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }
//     public void reverse(){ //O(n)
//         Node prev = null;
//         Node curr = tail = head;
//         Node next;

//         while(curr != null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }
//     }
//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.add(2,3);

//         ll.print();
//         ll.reverse();
//         ll.print();
//     }
// }

//Find and Remove Nth Node from End
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void addLast(int data){
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public void add(int idx,int data){
//         if(idx == 0){
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;
//         while(i < idx-1){
//             temp = temp.next;
//             i++;
//         }
//         //i = idx-1; temp ->prev
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }
//     public void deleteNthfromEnd(int n){
//         //calculate size
//         int sz = 0;
//         Node temp = head;
//         while(temp!=null){
//             temp = temp.next;
//             sz++;
//         }
//         if(n == sz){
//             head = head.next; //removeFirst
//             return;
//         }
//         //sz-n
//         int i = 1;
//         int iToFind = sz-n;
//         Node prev = head;
//         while(i<iToFind){
//             prev = prev.next;
//             i++;
//         }
//         prev.next = prev.next.next;
//         return;
//     }
//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.add(2,3);

//         ll.print();
//         ll.deleteNthfromEnd(3);
//         ll.print();
//     }
// }

//Check if LL is Palindrome
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
    
//     public Node findMid(Node head){
//         Node slow = head;
//         Node fast = head;

//         while(fast != null && slow.next != null){
//             slow = slow.next; //+1
//             fast = fast.next.next; //+2
//         }
//         return slow; //slow is my midNode
//     }
//     public boolean checkPalindrome(){
//         if(head == null || head.next==null){
//             return true;
//         }
//         //step1 - find mid
//         Node midNode = findMid(head);

//         //step2 - reverse 2nd half
//         Node prev = null;
//         Node curr = midNode;
//         Node next;
//         while(curr != null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }
//         Node right = prev; //right half head
//         Node left = head;

//         //step3 - check left half & right half
//         while(right != null){
//             if(left.data != right.data){
//                 return false;
//             }
//             left = left.next;
//             right = right.next;
//         }
//         return true;
//     }
//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//         ll.addFirst(1);
//         ll.addFirst(2);
//         ll.addFirst(2);
//         ll.addFirst(1);


//         ll.print();
//         System.out.println(ll.checkPalindrome());
//     }
// }

//Detecting Cycle in LL
// public class LinkedList {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }   
//     }
//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addFirst(int data){
//         //step1 => create new node
//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 => newNode next = head
//         newNode.next = head;//link

//         //step3 => head newNode
//         head = newNode;
//     }
//     public void print(){    ////O(n)
//         if(head == null){
//             System.out.println("ll is empty");
//             return;
//         }
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public static boolean isCycle(){//Floyd's cycle finding algorithm
//         Node slow = head;
//         Node fast = head;

//         while(fast != null && fast.next != null){
//             slow = slow.next;//+1
//             fast=fast.next.next;//+2
//             if(slow == fast){
//                 return true;//cycle existe
//             }
//         }
//         return false;//cycle doesn't exist
//     }
    
//     public static void removeCycle(){
//         //detect cycle
//         Node slow = head;
//         Node fast = head;
//         boolean cycle = false;
//         while(fast != null && fast.next != null){
//             slow = slow.next;
//             fast = fast.next.next;
//             if(fast == slow){
//                 cycle = true;
//                 break;
//             }
//         }
//         if(cycle == false){
//             return;
//         }
//         //find meeting point
//         slow = head;
//         Node prev = null;//last node
//         while(slow!= fast){
//             prev = fast;
//             slow = slow.next;
//             fast = fast.next;
//         }
//         //remove cycle -> last.next = null
//         prev.next = null;
//     }
//     public static void main(String args[]){
//         head = new Node(1);
//         Node temp = new Node(2);
//         head.next = temp;
//         head.next.next = new Node(3);
//         head.next.next.next = temp;

//         System.out.println(isCycle());
//         removeCycle();
//         System.out.println(isCycle());

//     }
// }


//LL in Java Collection Framwork
