///Stack using ArratList
// import java.util.ArrayList;
// public class StackB {
//     static class Stack{
//         static ArrayList<Integer> list = new ArrayList<>();
//         public static boolean isEmpty(){
//             return list.size() == 0;
//         }
//         //push
//         public static void push(int data){
//             list.add(data);
//         }

//         //pop
//         public static int pop(){
//             if(isEmpty()){
//                 return -1;
//             }
//             int top = list.get(list.size()-1);
//             list.remove(list.size()-1);
//             return top;
//         }
//         //peek
//         public static int peek(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return list.get(list.size()-1);
//         }
//     }
//     public static void main(String[] args) {
//         Stack s = new Stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }



///Stack using LinkedList
// import java.util.ArrayList;
// public class StackB {
//     static class Node {
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     static class Stack{
//         static Node head = null;

//         public static boolean isEmpty(){
//             return head == null;
//         }
//         //push
//         public static void push(int data){
//             Node newNode = new Node(data);
//             if(isEmpty()){
//                 head = newNode;
//                 return;
//             }
//             newNode.next = head;
//             head = newNode;
//         }
//         //pop
//         public static int pop(){
//             if(isEmpty()){
//                 return -1;
//             }
//             int top = head.data;
//             head = head.next;
//             return top;
//         }
//         //peek
//         public static int peek(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return head.data;
//         }
//     }
//     public static void main(String[] args) {
//         Stack s = new Stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }

//Stack using Collections Framwork
// import java.util.*;
// public class StackB {
//     public static void main(String[] args) {
//         // Stack s = new Stack();
//         Stack<Integer> s = new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }


//Push at Bottom of Stak
// import java.util.*;
// public class StackB {
//     public static void pushAtBottom(Stack<Integer> s,int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top = s.pop();
//         pushAtBottom(s, data);
//         s.push(top);
//     }
//     public static void main(String[] args) {
//         Stack<Integer> s = new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         pushAtBottom(s,4);
//         while(!s.isEmpty()){
//             System.out.println(s.pop());
//         }
//     }
// }


///Reverse a String using Stack
// import java.util.*;
// public class StackB {
//     public static String reverseString(String str){
//         Stack<Character> s = new Stack<>();
//         int idx =0;
//         while(idx < str.length()){
//             s.push(str.charAt(idx));
//             idx++;
//         }
//         StringBuilder result = new StringBuilder("");
//         while(!s.isEmpty()){
//             char curr = s.pop();
//             result.append(curr);
//         }
//         return result.toString();
//     }
//     public static void main(String[] args) {
//         String str = "abc";
//         String result = reverseString(str);
//         System.out.println(result);
//     }
// }


//Reverse a Stack
// import java.util.*;
// public class StackB {
//     public static void pushAtBottom(Stack<Integer> s,int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top = s.pop();
//         pushAtBottom(s, data);
//         s.push(top);
//     }
//     public static void reverseStack(Stack<Integer>s){
//         if(s.isEmpty()){
//             return;
//         }
//         int top = s.pop();
//         reverseStack(s);
//         pushAtBottom(s, top);
//     }
//     public static void printStack(Stack<Integer>s){
//         while(!s.isEmpty()){
//             System.out.println(s.pop());
//         }
//     }
//     public static void main(String[] args) {
//         Stack<Integer> s = new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         reverseStack(s);
//         printStack(s);
//     }
// }



///Stock Span Problem
// import java.util.*;
// public class StackB {
//     public static void stockSpan(int stocks[],int span[]){
//         Stack<Integer> s = new Stack<>();
//         span[0] = 1;
//         s.push(0);

//         for(int i=1;i<stocks.length;i++){
//             int currPrice = stocks[i];
//             while(!s.isEmpty() && currPrice > stocks[s.peek()]){
//                 s.pop();
//             }
//             if(s.isEmpty()){
//                 span[i] = i+1;
//             }else{
//                 int prevHigh = s.peek();
//                 span[i] = i-prevHigh;
//             }
//             s.push(i);
//         }
//     }
//     public static void main(String[] args) {
//         int stocks[] = {100,80,60,70,60,85,100};
//         int span[] = new int[stocks.length];
//         stockSpan(stocks,span);

//         for(int i=0;i<span.length;i++){
//             System.out.println(span[i]+" ");
//         }
//     }
// }

// Next greater element
import java.util.*;
public class StackB {
    public static void main(String[] args) {// O(n)
        int arr[] = {5,2,7,3,4,0,9};
        Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[arr.length];

        for(int i=arr.length-1;i>=0;i--){
            //1 - while
            while(!s.isEmpty() && arr[s.peek()] <= arr[i]){
                s.pop();
            }
            // 2-  if-else
            if(s.isEmpty()){
                nxtGreater[i] = -1;
            }else{
                nxtGreater[i] = arr[s.peek()];
            }
            // 3  push in s
            s.push(i);
        }
        for(int i=0;i<nxtGreater.length;i++){
            System.out.print(nxtGreater[i]+" ");
        }
        System.out.println();
    }
}


//Valid Parentheses
// import java.util.*;
// public class StackB {
//      public static boolean isValid(String str){
//         Stack<Character> s = new Stack<>();

//         for(int i=0;i<str.length();i++){
//             char ch = str.charAt(i);

//             if(ch == '(' || ch == '{'|| ch == '['){//opening
//                 s.push(ch);
//             }else{
//                 if(s.isEmpty()){
//                     return false;
//                 }
//                 if((s.peek() == '(' && ch ==')') //()
//                     ||(s.peek() == '{'&& ch == '}')//{}
//                     ||(s.peek() == '[' && ch ==']')){//[]
//                         s.pop();
//                     }else{
//                         return false;
//                     }
//                 }
//             }
//             if(s.isEmpty()){
//                 return true;
//             }else{
//                 return false;
//             }
//         }
//     public static void main(String[] args) {
//         String str = "({})[]";//true
//         System.out.println(isValid(str));
//     }
// }


//Duplicate Perenthese
// import java.util.*;
// public class StackB {
//     public static boolean isDuplicate(String str){//O(n)
//         Stack<Character> s = new Stack<>();

//         for(int i=0; i<str.length();i++){
//             char ch = str.charAt(i);
//             //closing        
//             if(ch == ')'){
//                 int count = 0;
//                 while(s.pop() != '('){
//                     count++;
//                 }
//                 if(count < 1){
//                     return true;//duplicate
//                 }
//             }else{
//                 //opening
//                 s.push(ch);
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         String str = "((a+b))";
//         String str2 ="(a-b)";
//         System.out.println(isDuplicate(str2));
//     }
// }



//Max Area in Histogram
// import java.util.*;
// public class StackB {
//     public static void maxArea(int arr[]){
//         int maxArea = 0;
//         int nsr[] = new int[arr.length];
//         int nsl[] = new int[arr.length];

//         //Next Smaller Right -O(n)
//         Stack<Integer> s = new Stack<>();
//         for(int i=arr.length-1;i>=0;i--){
//             while(!s.isEmpty() && arr[s.peek()] >=arr[i]){
//                 s.pop();
//             }
//             if(s.isEmpty()){
//                 nsr[i] = arr.length;
//             }else{
//                 nsr[i]=s.peek();
//             }
//             s.push(i);
//         }
//         //Next Smaller Left  -O(n)
//         s = new Stack<>();
//         for(int i=0;i<arr.length;i++){
//             while(!s.isEmpty() && arr[s.peek()] >=arr[i]){
//                 s.pop();
//             }
//             if(s.isEmpty()){
//                 nsl[i] = -1;
//             }else{
//                 nsl[i]=s.peek();
//             }
//             s.push(i);
//         }
//         //Current Area : width = j-i-1 = nsr[i]-nsl[i]-1  -O(n)
//         for(int i=0;i<arr.length;i++){
//             int height = arr[i];
//             int width = nsr[i]-nsl[i]-1;
//             int currArea = height*width;
//             maxArea = Math.max(currArea,maxArea);
//         }
//         System.out.println("max area in histogram = "+ maxArea);

//     }
//     public static void main(String[] args) {
//         int arr[] = {1,1};//heights in histogram
//         maxArea(arr);
//     }
// }