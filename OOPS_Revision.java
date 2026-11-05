// public class OOPS_Revision {
//     public static void main(String args[]){
//         Pen p1 = new Pen();
//         p1.setColor("Blue");
//         System.out.println(p1.color);
//         p1.setTip(5);
//         System.out.println(p1.tip);

        
//     }
// }



// class Pen{
//     String color;
//     int tip;

//     int getColor(){

//     }

//     void setColor(String newColor){
//         color = newColor;
//     }
//     void setTip(int newTip){
//         tip = newTip;
//     }
// }


//Constructors
// public class OOPS_Revision {
//     public static void main(String args[]){
//         Student s1 = new Student();
//         Student s2 = new Student("Anuj");
//         Student s3 = new Student(123);
//         // Student s4 = new Student("aman",234);

//         Student s2 = new Student(s1);
//         s2.password = "xyz";
//     }
// }
// class Student{
//     String name;
//     int roll;
//     String password;
    
//     Student(){
//         System.out.println("constructor is called..");
//     }

//     Student(String name){
//         this.name = name;
//     }
//     Student(int roll){
//         this.roll = roll;
//     }
// }