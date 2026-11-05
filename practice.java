//  import java.util.*;
 
//  public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         int number1 = sc.nextInt();

//         int number2 = sc.nextInt();

//         int number3 = sc.nextInt();

//         int average=number1+number2+number3;

//         System.out.print(average);
         


//     }
//  }


// import java.util.*;

// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         int side=sc.nextInt();
        

//         int area = 4*side;
        
//         System.out.print("area of the square is:" + area);
//     }
// }

// import java.util.*;

// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         float pencil=sc.nextFloat();
//         float pen=sc.nextFloat();
//         float eraser=sc.nextFloat();

//         float total_bill=pencil+pen+eraser;
//         System.out.println("bill is:" + total_bill);

//         float newBill = total_bill+(0.18f*total_bill);

//         System.out.println("bill with 18% gst:"+ newBill);
        
//     }
// }

// import java.util.*;
// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter number:");
//         int num=sc.nextInt();

//         if(num>0){
//             System.out.println("number is positive");

//         }else{
//             System.out.print("number is negative");
//         }
//     }
// }

// import java.util.*;
// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter day(1-7):");
//         int day=sc.nextInt();

//         switch(day){
//             case 1:System.out.print("monday");
//             break;
//             case 2:System.out.print("tuesday");
//             break;
//             case 3:System.out.print("wensday");
//             break;
//             case 4:System.out.print("thrusday");
//             break;
//             case 5:System.out.print("friday");
//             break;
//             case 6:System.out.print("saturday");
//             break;
//             case 7:System.out.print("sunday");
//             break;
//             default:System.out.print("invalid day");
//         }

        
//     }
// }

// import java.util.*;
// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter year:");
//         int year=sc.nextInt();

//         boolean x =(year % 4)== 0;
//         boolean y =(year % 100)!= 0;
//         boolean z =((year % 100 == 0) &&(year % 400 == 0));
        
//         if(x &&(y||z)){
//             System.out.println(year +"is a leap year");
//         }else {
//             System.out.print(year + "is not a leap year");
//         }
//     }
// }


// import java.util.*;
// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         int number;
//         int choice;
//         int evenSum =0;
//         int oddSum = 0;

//         do{
//             System.out.print("enter the number:");
//             number =sc.nextInt();

//             if(number % 2 == 0){
//                 evenSum += number;
//             }else{
//                 oddSum += number;
//             }


//                 System.out.println("do you want to continue? Press 1 for for yes or o for no:");

//             choice = sc.nextInt();
//         }while(choice==1);

//         System.out.println("sum of even nubers:"+evenSum);
//         System.out.println("sum of odd numbers:"+oddSum);
//     }
// }

// import java.util.*;
// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter the number:");
//         int num = sc.nextInt();
//         int fact =1;

//         for(int i=1;i<=num;i++){
//             fact*=i;
//         }
//         System.out.print("factorial:"+fact);
//     }
// }

// import java.util.*;
// public class practice{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter the number:");
//         int n = sc.nextInt();

//         for(int i=1;i<=10;i++){
//             System.out.println(n+"*"+i+"="+n*i);
//         }
        
//     }
// }

import java.lang.reflect.Array;
import java.util.LinkedList;
import java.util.Scanner;

///function questions//
// public class practice{
//     public static int average(int a,int b,int c){

//         return (a+b+c)/3;
//     }
//     public static void main(String args[]){
//         int a = 5;
//         int b = 5;
//         int c = 5;
//         System.out.println(average(a,b,c)); 
//     }
// }

// import java.util.*;
// public class practice{
//     public static boolean isEven(int n){
//         if(n % 2 == 0){
//             return true;
//         }else{
//             return false;
//         }
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int num;

//         System.out.print("enter an integer:");
//         num = sc.nextInt();

//         if(isEven(num)){
//             System.out.print("number is even");
//         }else{
//             System.out.print("number is odd");
//         }
//     }
// }


// import java.util.*;
// public class function{
//     public static boolean isPalidrome(int n){
//         int Palidrome = n;
//         int reverse = 0;
//         while(Palidrome !=0){
//             int rem = Palidrome % 10;
//             reverse = reverse *10 +rem;
//             Palidrome = Palidrome / 10;
//         }
//         if(n == reverse){
//                 return true;
//             }
//             return false;
//     }
//     public static void main(String args[]){
//         System.out.println("entr a number:");
//     Scanner sc = new Scanner(System.in);
//     int Palidrome = sc.nextInt();

//     if(isPalidrome(Palidrome)){
//         System.out.print("number:"+ Palidrome +"is a palimdrome");
//     }else{
//         System.out.print("number:"+ Palidrome +"is not a palindrome");
//     }
//     }
// }


// import java.util.*;
// public class function{
//     public static int sumDigits(int n){
//         int sum = 0;
//         while(n>0){
//             int lastDigit = n % 10;
//             sum +=lastDigit;
//             n /= 10;
//         }
//         return sum;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter a number:");
//         int digits = sc.nextInt();
//         System.out.println("the sum is "+ sumDigits(digits));
//     }
// }

// public class practice {
//     public static void subarray(int nums[]){
//         int ts=0;
//         for(int i=0;i<nums.length;i++){
//             for(int j=i;j<nums.length;j++){
//                 for(int k=i;k<j;k++){
//                     System.out.print(nums[k]+" ");
//                 }
//                 ts++;
//                 System.out.println();
//             }
//             System.out.println();
//         }
//         System.out.println(ts);
//     }
//     public static void main(String[] args) {
//         int nums []={2,4,6,8,10};
//         subarray(nums);
//     }
// }

// public class practice{
//         public static void kadanes(int numbers[]){
//             int ms=Integer.MIN_VALUE;
//             int cs = 0;
//             for(int i=0;i<numbers.length;i++){
//                 cs +=numbers[i];
//                 if(cs<0){
//                     cs = 0;
//                 }
//                 ms=Math.max(cs,ms);
//             }
//             System.out.println("max sum is :"+ms);
//         }
//         public static void main(String args[]){
//                 int numbers[]={2,4,6,8,10};
//                 kadanes(numbers);
//         }
// }

// public class practice {
//     public static boolean searchMatrix(int matrix[][],int key){
//         for(int i=0;i<matrix.length;i++){
//             for(int j=0;j<matrix[0].length;j++){
//                 if(matrix[i][j]==key){
//                     System.out.print("found at cell("+i+","+j+")");
//                     return true;
//                 }
//             }
//         }
//         System.out.print("key not found");
//         return false;
//     }
//     public static void main(String[] args) {
//         int matrix[][] = new int[3][3];
//         int n = matrix.length;
//         int m=matrix[0].length;
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 matrix[i][j]=sc.nextInt();
//             }
//         }
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 System.out.print(matrix[i][j]+" ");
//             }
//             System.out.println();
//         }
//         searchMatrix(matrix, 9);
//     }
// }


// public class practice {
//     public static void printDec(int n){
//         if(n == 1){
//             System.out.println(n);
//             return;
//         }
//         System.out.print(n+" ");
//         printDec(n-1);
//     }
//     public static void main(String[] args) {
//         int n = 10;
//         printDec(n);
//     }
// }

// public class practice {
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

//     public static void main(String[] args) {
        
//     }
// }


// import java.util.ArrayList;
// public class practice {

//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();
//         int max = Integer.MIN_VALUE;
//         list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(5);

//         for(int i=0;i<list.size();i++){
//             if(max <list.get(i)){
//                 max = list.get(i);
//             }
//         }
//         System.out.println("max element ="+ max);
//     }
// }

// public class practice {
//     public static class Node {
//         int data;
//         Node next;

//         public Node (int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public static Node head;
//     public static Node tail;

//     public void addFirst(int data){
//         Node newNode = new Node(data);
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         newNode.next = head;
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
//     public void add(int idx,int data){
//         Node newNode = new Node(data);
//         Node temp = head;
//         int i=0;
//         while(i<idx-1){
//             temp = temp.next;
//             i++;
//         }
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }
//     public int removeFirst(){
//         int val = head.data;
//         head = head.next;
//         return val;
//     }
//     public void reverse(){
//         Node prev = null;
//         Node curr = tail = head;
//         Node next;

//         while(curr!=null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }

//     }
//     public static void main(String[] args) {
//         LinkedList ll = new LinkedList();
//         ll.addFirst(1);
//         ll.addFirst(2);
//         ll.addFirst(3);
//         ll.addFirst(4);
//         ll.add(1,5);
//         ll.print();
//         ll.removeFirst();
//     }
// }

// import java.util.LinkedList;;
// public class practice {

//     public static void main(String[] args) {
//         LinkedList<Integer> LL = new LinkedList<>();
//         LL.addLast(1);
//         LL.addLast(1);
//         LL.addLast(2);
//         LL.addFirst(3);
//         LL.addFirst(4);
//         LL.removeFirst();
//         LL.removeLast();
//         System.out.println(LL);
//     }
// }

// public class practice {
//     public static void printDec(int n){
//             if(n==1){
//                 System.out.println(n);
//                 return;
//             }
//             printDec(n-1);
//             System.out.println(n+" ");
            
//         }
//     public static void main(String[] args) {
//         int n = 10;
//         printDec(n);
//     }
// }

// public class practice {
//     public static int fact(int n){
//             if(n==0){
//                 return 1;
//             }
//             int fnm1 = fact(n-1);
//             int fn = n*fnm1;
//             return fn;
//         }
//     public static void main(String[] args) {
//         int n = 5;
//         System.out.println(fact(n));
//     }
// }

// public class practice {
//     public static int printfib(int n){
//         if(n == 0 || n == 1){
//         return n;
//     }
//            int fibnm2 = printfib(n-2);
//            int fibnm1 = printfib(n-1);
//            int fib = fibnm1+fibnm2;
//            return fib;
//         }
//     public static void main(String[] args) {
//         int n = 25;
//         System.out.println(printfib(n));
//     }
// }

// public class practice {
//     public static void main(String[] args) {
//         Student s1 = new Student("Anuj");
//         System.out.println(s1.name);
//     }
// }

// class Student{
//     String name;
//     int roll;

//     Student(String name){
//         this.name = name;
//     }
// }

// public class practice {
//     public static class Node{
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public static Node head;
//     public  static Node tail;

//     public void addFirst(int data){
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }
//         Node newNode = new Node(data);
//         newNode.next = head;
//         head = newNode;

//     }
//     public static void main(String[] args) {
//         LinkedList ll = new LinkedList();
//         ll.addFirst(1);
//         ll.addFirst(2);
//     }
// }

import java.util.*;
public class practice {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
