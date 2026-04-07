// public class OOPS{
//     public static void main(String args[]){
//         Pen p1 = new Pen();
//         p1.setColor("Blue");
//         System.out.println(p1.color);
//         p1.setTip(5);
//         System.out.print(p1.tip);

//         BankAccount myAcc = new BankAccount();
//         myAcc.username = "Anujkumar";
//         myAcc.setPasswrd("abcdefg");

//     }
// }

// class BankAccount{
//     public String username;
//     private String password;
//     public void setPasswrd(String pwd){
//         password = pwd;
//     }
// }


// class Pen{
//     String color;
//     int tip;
//     void setColor(String newColor){
//         color = newColor;
//     }
//     void setTip(int newTip){
//         tip = newTip;
//     }
// }

// class Studen{
//     String name;
//     int age;
//     float percentage;

//     void calcPercentage(int phy,int chem,int math){
//         percentage = (phy+chem+math)/3;
//     }
// }


///Getters & SEtters//
// public class OOPS{
//     public static void main(String args[]){
//         Pen p1 = new Pen();
//         p1.setColor("Blue");
//         System.out.println(p1.getColor());
//         p1.setTip(5);
//         System.out.println(p1.getTip());

//     }
// }

// class Pen{
//     private String color;
//     private int tip;

//     String getColor(){
//         return this.color;
//     }

//     int getTip(){
//         return this.tip;
//     }
//     void setColor(String newColor){
//         this.color = newColor;;
//     }
//     void setTip(int newTip){
//         this.tip = tip;
//     }
// }


////Constructors////
// public class OOPS{
//     public static void main(String args[]){
//         Student s1 = new Student();
//         s1.name = "Anuj";
//         s1.roll = 423;
//         s1.password = "abcd";
//         s1.marks[0] = 100;
//         s1.marks[1] = 90;
//         s1.marks[2] =80;
//         // Student s2 = new Student("Anuj");
//         // Student s3 = new Student(123);
//         Student s2 = new Student(s1);
//         s2.password = "xyz";
//         s1.marks[2] = 100;
//         for(int i=0;i<3;i++){
//             System.out.println(s2.marks[i]);
//         }
//     }
// }

// class Student{
//     String name;
//     int roll;
//     String password;
//     int marks[];
//     //copy constructor//
//     //shallow copy constructor;
//     // Student(Student s1){
//     //     marks = new int[3];
//     //     this.name = s1.name;
//     //     this.roll = s1.roll;
//     //     this.marks = s1.marks;
//     // }

//     //deep copy constructor
//         Student(Student s1){
//             marks = new int[3];
//             this.name = s1.name;
//             this.roll = s1.roll;
//             for(int i=0;i<marks.length;i++){
//                 this.marks[i] = s1.marks[i];
//             }
            
//         }    
        
//     //non-paramaterized//
//     Student(){
//         marks = new int[3];
//         System.out.println("constructor is called...");
//     }
//     //parameterized//
//     Student(String name){
//         marks = new int[3];
//         this.name = name;
//     }
//     Student(int roll){
//         marks = new int[3];
//         this.roll = roll;
//     }
// }

// public class OOPS{
//     public static void main(String args[]){
        // Dog dobby = new Dog();
        // dobby.eat();
        // dobby.legs = 4;
        // System.out.println(dobby.legs);

//     }
// }
//Base Class
// class Animal{
//     String color;
//     void eat(){
//         System.out.println("eats");
//     }
//     void breathe(){
//         System.out.println("breathes");
//     }
// }
// //Derived Class /subclass
// //single level inheritance
// // class Fish extends Animal{
// //     int fins;
// //     void swim(){
// //         System.out.println("swims in water");
// //     }
// // }

// //multilevel inheritance
// // class Mammals extends Animal{
// //     int legs;
// // }
// // class Dog extends Mammals{
// //     String breed;
// // }

// //hierarchial Inheritance
// class Mammals extends Animal{
//     void walk(){
//         System.out.println("walk");
//     }
// }
// class Fish extends Animal{
//     void swim(){
//         System.out.println("walk");
//     }
// }
// class Bird extends Animal{
//     void fly(){
//         System.out.println("fly");
//     }
// }

//Methon Overloading
// public class OOPS{
//     public static void main(String args[]){
//         Calculator calc = new Calculator();
//         System.out.println(calc.sum(1,2));
//         System.out.println(calc.sum((float)1.5,(float)2.5));
//         System.out.println(calc.sum(1,2,3));
//     }
// }
// class Calculator{
//     int sum(int a, int b){
//         return a+b;
//     }
//     float sum(float a, float b){
//         return a+b;
//     }
//     int sum(int a,int b, int c){
//         return a + b + c;
//     }

// }

//method overriding
// public class OOPS{
//     public static void main(String args[]){
//         Deer d = new Deer();
//         d.eat();
//     }
// }
// class Animal{
//     void eat(){
//         System.out.println("eats anything");
//     }
// }
// class Deer extends Animal{
//     void eat(){
//         System.out.println("eats grass");
//     }
// }

//Packages in java
// import java.util.*;
// public class OOPS{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         System.out.println(a);
//     }
// }

//Abstract Class
// public class OOPS{
//     public static void main(String args[]){
//         // Horse h = new Horse();
//         // h.eat();
//         // h.walk();
//         // System.out.println(h.color);
//         Mustang myHorse = new Mustang();
//     }
// }
// abstract class Animal{
//     String color;
//     Animal(){
//         System.out.println("animal constructor called");
//     }
//     void eat(){
//         System.out.println("animal eats");
//     }
//     abstract void walk();
// }
// class Horse extends Animal{
//     Horse(){
//         System.out.println("horse constructor called");
//     }
//     void changecolor(){
//         color = "dark brown";
//     }
//     void walk(){
//         System.out.println("walks on 4 legs");
//     }
// }
// class Mustang extends Horse{
//     Mustang(){
//         System.out.println("Mustang constructor called");
//     }
// }
// class Chicken extends Animal{
//     void changecolor(){
//         color = "yellow";
//     }
//     void walk(){
//         System.out.println("walk on 2 legs");
//     }
// }

//interfaces
// public class OOPS{
//     public static void main(String args[]){
//         Queen q = new Queen();
//         q.moves();
//     }
// }
// interface ChessPlayer{
//     void moves();
// }
// class Queen implements ChessPlayer{
//     public void moves(){
//         System.out.println("up,down,left,right,diagonal(in all 4 diractions)");
//     }
// }
// class Rook implements ChessPlayer{
//     public void moves(){
//         System.out.println("up,down,left,right");
//     }
// }
// class King implements ChessPlayer{
//     public void moves(){
//         System.out.println("up,down,left,right,diagonal(by 1 step)");
//     }
// }

// public class OOPS{
//     public static void main(String args[]){
//         Beer b = new Beer();
//         b.eatAnimals();
//         b.eatPlants();
//     }
// }
// interface Herbivore{
//     void eatPlants();
// }
// interface Carnivore{
//     void eatAnimals();
// }
// class Beer implements Herbivore,Carnivore{
//     public void eatPlants(){
//         System.out.println("Bear eats berries, fruits, and plants.");
//     }
//     public void eatAnimals(){
//         System.out.println("Beer eats fish and small animals"); 
//     }
// }

//Static Keyword
// public class OOPS{
//     public static void main(String args[]){
//         Student s1 = new Student();
//         s1.schoolName = "CBSE";

//         Student s2 = new Student();
//         System.out.println(s2.schoolName);


//     }
// }
// class Student {
//     String name;
//     int roll;
//     static String schoolName;

//     void setName(String name){
//         this.name = name;
//     }
//     String getName(){
//         return this.name;
//     }
// }

//Super Keyword
// public class OOPS{
//     public static void main(String args[]){
//         Horse h = new Horse();
//         System.out.println(h.color);
//     }
// }
// class Animal{
//     String color;
//     Animal(){
//         System.out.println("animal construcor is called");
//     }
// }
// class Horse extends Animal{
//     Horse(){
//         super.color="bronw";
//         System.out.println("horse constructor is called");
//     }
// }

//OOPS question practice
// import java.util.*;
// public class OOPS{
//     public static void main(String args[]){

//     }
// }
// class complex{

// }