// import java.util.*;
// public class strings{
//     public static void main(String args[]){
        // String str1 = "abcd";
        // String str2 = new String("xyz");
        //strings are IMMUTABLE//

        // Scanner sc=new Scanner(System.in);
        // String name;
        // name = sc.nextLine();
        // System.out.println(name);

        //string length
//         String fullname="Tony Stark";
//         System.out.println(fullname.length());


//     }
// }


//string charAt Method
// import java.util.*;
// public class strings{
//     //print particular word of string
//     public static void printLetters(String str){
//         for(int i=0;i<str.length();i++){
//             System.out.print(str.charAt(i)+" ");
//         }
//         System.out.println();

//     }

//     public static void main(String args[]){
//         String firstName = "Anuj";
//         String lastName = "Kumar";
//         String fullName = firstName+" "+lastName;
//         // System.out.print(fullName.charAt(3));
//         printLetters(fullName);
//     }
// }


//check if string is palindrome or not//
// public class strings{
//     public static boolean isPalindrome(String str){
//         for(int i=0; i<str.length()/2; i++){
//             if(str.charAt(i) != str.charAt(str.length()-1-i)){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String args[]){
//         String str = "anuj";
//         System.out.println(isPalindrome(str));

//     }
// }


//Get Shortest Path
// public class strings{
//     public static float GetShortestPath(String path){
//         int x = 0, y = 0;
//         for(int i=0;i<path.length();i++){
//             char dir=path.charAt(i);
//             //South
//             if(dir=='S'){
//                 y--;
//             }
//             //north
//             else if(dir == 'N'){
//                 y++;
//             }
//             //West
//             else if(dir == 'W'){
//                 x--;
//             }
//             //west
//             else{
//                 x++;
//             }
//         }
//         int X2=x*x;
//         int Y2=y*y;
//         return (float)Math.sqrt(X2 + Y2);
//     }

//     public static void main(String args[]){
//         String path = "WNEENESENNN";
//         System.out.println(GetShortestPath(path));
//     } 
// }

//comparision of string
// public class strings{
//     public static void main(String args[]){
//         String s1="tony";
//         String s2="tony";
//         String s3=new String ("tony");
//         if(s1.equals(s3)){
//             System.out.println("Strings are equal");
//         }else{
//             System.out.println("Strings are not equal");
//         }
//     }
// }


//substring
public class strings{
    public static String substring(String str,int si,int ei){
        String substr = "";
        for(int i=si;i<ei;i++){
            substr += str.charAt(i);
        }
        return substr;
    }

    public static void main(String args[]){
        String str = "Helloworld";
        // System.out.println(substring(str, 0, 5));
        System.out.println(str.substring(0,5));
    }
}


//print largest string
// public class strings{
//     public static void main(String args[]){
//         String fruits[]= {"apple","mango","banana"};

//         String largest = fruits[0];
//         for(int i=1;i<fruits.length;i++){  
//             if(largest.compareTo(fruits[i])<0){
//                 largest = fruits[i];
//             }
//         }
//         System.out.println(largest);
//     }
// }


//String Builder
// public class strings{
//     public static void main(String args[]){
//         StringBuilder sb = new StringBuilder("");
//         for(char ch ='a'; ch<='z';ch++){
//             sb.append(ch);
//         }
//         System.out.println(sb);
//     }
// }

///Q-Convert Letters to Uppercase
// public class strings{
//     public static String toUpperCase(String str){
//         StringBuilder sb = new StringBuilder("");

//         char ch = Character.toUpperCase(str.charAt(0));
//         sb.append(ch);
//         for(int i=1;i<str.length();i++){
//             if(str.charAt(i) == ' ' && i<str.length()-1){
//                 sb.append(str.charAt(i));
//                 i++;
//                 sb.append(Character.toUpperCase(str.charAt(i)));
//             }else{
//                 sb.append(str.charAt(i));
//             }
//         }
//         return sb.toString();
//     } 

//     public static void main(String args[]){
//         String str = "hi, i am Anuj";
//         System.out.println(toUpperCase(str));
//     }
// }


///Q-String compression
// public class strings{
//     public static String compress(String str){
//         String newStr ="";
//         for(int i=0;i<str.length();i++){
//             Integer count = 1;
//             while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
//                 count++;
//                 i++;
//             }
//             newStr +=str.charAt(i);
//             if(count > 1){
//                 newStr += count.toString(i);
//             }
//         }
//         return newStr;
//     } 

//     public static void main(String args[]){
//         String str = "aaabbcccdd";
//         System.out.println(compress(str));
//     }
// }


///String Question Practice
// import java.util.*;
// public class strings{
//     public static void main(String args[]){
//         // String str = new Scanner(System.in).next();
//         String str = "anuj";
//         int count = 0;
//         for(int i=0;i<str.length();i++){
//             char ch = str.charAt(i);
//             if(ch == 'a'|| ch =='e'|| ch =='i'||ch =='o'||ch =='u'){
//                 count++;
//             }

//         }
//         System.out.println("count of vowels is :"+count);
//     }
// }