// import java.util.LinkedList;

// public class LLFramwork {
//     public static void main(String[] args) {

        // LinkedList<Integer> ll = new LinkedList<>();

//         ll.addLast(1);
//         ll.addLast(2);
//         ll.addFirst(0);
//         System.out.println(ll);

//         ll.removeLast();
//         ll.removeFirst();
//         System.out.println(ll);

//     }
// }

// Merge Sort o LL
// import java.util.LinkedList;
// public class LLFramwork {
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
//     private Node getMid(Node head){
//         Node slow = head;
//         Node fast = head.next;

//         while(fast != null && fast.next != null){
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         return slow;//mid node
//     }
//     private Node merge(Node head1 , Node head2){
//         Node mergedLL = new Node(-1);
//         Node temp = mergedLL;
//         while(head1 != null && head2 != null){
//             if(head1.data <=head2.data){
//                 temp.next = head1;
//                 head1=head1.next;
//             }else{
//                 temp.next=head2;
//                 head2 = head2.next;
//                 temp = temp.next;
//             }
//         }
//         while(head1 != null){
//             temp.next=head1;
//             head1=head1.next;
//             temp=temp.next;
//         }
//         while(head2 != null){
//             temp.next = head2;
//             head2 = head2.next;
//             temp = temp.next;
//         }
//         return mergedLL.next;
//     }
//     public Node mergeSort(Node head){
//         if(head == null || head.next != null){
//             return head;
//         }
//         //find mid
//         Node mid = getMid(head);
//         //left & right Ms
//         Node rightHead = mid.next;
//         mid.next = null;
//         Node newLeft = mergeSort(head);
//         Node newRight = mergeSort(rightHead);
        
//         //merge
//         return merge(newLeft,newRight);
//     }

//     public static void main(String args[]){
//         LinkedList ll= new LinkedList();
//          ll.addFirst(1);
//         ll.addFirst(2);
//         ll.addFirst(3);
//         ll.addFirst(4);
//         ll.addFirst(5);

//         ll.print();
//         ll.head = ll.mergeSort(ll.head);
//         ll.print();
//     }
// }


//Zig-Zag in LL
// public class LLFramwork {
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
//     public void zigZag(){
//         //find mid
//         Node slow = head;
//         Node fast = head.next;
//         while(fast != null && fast.next != null){
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         Node mid = slow;
//         //reverse 2nd half
//         Node curr = mid.next;
//         mid.next = null;
//         Node prev = null;
//         Node next;

//         while(curr != null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }
//         Node left = head;
//         Node right = prev;
//         Node nextL,nextR;

//         //alternate merge - zig-zag merge
//         while(left != null && right != null){
//             nextL = left.next;
//             left.next = right;
//             nextR = right.next;
//             right.next = nextL;

//             left = nextL;
//             right = nextR;
//         }
//     }

//     public static void main(String args[]){
//         LinkedList ll = new LinkedList();
//         ll.addLast(1);
//         ll.addLast(2);
//         ll.addLast(3);
//         ll.addLast(4);
//         ll.addLast(5);

//         ll.print();
//         ll.zigZag();
//         ll.print();
//     }
// }


//Doubly LL
// public class LLFramwork {
//         public class  Node {
//                 int data;
//                 Node next;
//                 Node prev;

//                 public Node(int data){
//                         this.data = data;
//                         this.next = null;
//                         this.prev = null;
//                 }  
//         }
//         public static Node head;
//         public static Node tail;
//         public static int size;

//         //addFirst
//         public void addFirst(int data){
//                 Node newNode = new Node(data);
//                 size++;
//                 if(head == null){
//                         head = tail = newNode;
//                         return;
//                 }
//                 newNode.next = head;
//                 head.prev = newNode;
//                 head = newNode;
//         }
//         public int removeFirst(){
//                 if(head == null){
//                         System.out.println("DLL id empty");
//                         return Integer.MIN_VALUE;
//                 }
//                 if(size == 1){
//                         int val = head.data;
//                         head = tail = null;
//                         size--;
//                         return val;
//                 }
//                 int val = head.data;
//                 head = head.next;
//                 head.prev = null;
//                 size--;
//                 return val;
//         }
//         public void print(){
//                 Node temp = head;
//                 while(temp != null){
//                         System.out.print(temp.data+"<->");
//                         temp = temp.next;
//                 }
//                 System.out.println("null");
//         }
//         public static void main(String[] args) {
//                 DoubleLL dll = new DoubleLL();
//                 dll.addFirst(3);
//                 dll.addFirst(2);
//                 dll.addFirst(1);

//                 dll.print();
//                 System.out.println(dll.size);

//                 dll.removeFirst();
//                 dll.print();
//                 System.out.println(dll.size);
//         }
// } 


//reverse a doubly linked list
public class LLFramwork {
        public class  Node {
                int data;
                Node next;
                Node prev;

                public Node(int data){
                        this.data = data;
                        this.next = null;
                        this.prev = null;
                }  
        }
        public static Node head;
        public static Node tail;
        public static int size;

        //addFirst
        public void addFirst(int data){
                Node newNode = new Node(data);
                size++;
                if(head == null){
                        head = tail = newNode;
                        return;
                }
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
        }
        public int removeFirst(){
                if(head == null){
                        System.out.println("DLL id empty");
                        return Integer.MIN_VALUE;
                }
                if(size == 1){
                        int val = head.data;
                        head = tail = null;
                        size--;
                        return val;
                }
                int val = head.data;
                head = head.next;
                head.prev = null;
                size--;
                return val;
        }
        public void print(){
                Node temp = head;
                while(temp != null){
                        System.out.print(temp.data+"<->");
                        temp = temp.next;
                }
                System.out.println("null");
        }

        public void reverse(){
                Node curr = head;
                Node prev = null;
                Node next;

                while(curr != null){
                        next = curr.next;
                        curr.next = prev;
                        curr.prev = next;

                        prev = curr;
                        curr = next;
                }
                head = prev;
        }
        public static void main(String[] args) {
                DoubleLL dll = new DoubleLL();
                dll.addFirst(3);
                dll.addFirst(2);
                dll.addFirst(1);

                dll.print();
                dll.reverse();
                dll.print();
        }
}