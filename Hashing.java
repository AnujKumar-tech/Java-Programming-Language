// import java.util.*;
// import java.util.HashMap;
// public class Hashing {
//     public static void main(String[] args) {
//         //create
//         HashMap<String,Integer> hm = new HashMap<>();

//         //insert - 0(1)
//         hm.put("India",100);
//         hm.put("China",150);
//         hm.put("US",50);

//         System.out.println(hm);

//         //Get - 0(1)
//         int population = hm.get("India");
//         System.out.println(hm.get("Indonesia"));  //return null
//         System.out.println(population);

//         //ContainsKey -0(1)
//         System.out.println(hm.containsKey("India")); //true
//         System.out.println(hm.containsKey("Indonesia")); //false

//         //Remove - 0(1)
//         System.out.println(hm.remove("China"));
//         System.out.println(hm);

//         //Size 
//         System.out.println(hm.size());

//         //Clear
//         hm.clear();

//         //Is Empty
//         System.out.println(hm.isEmpty());

//     }
// }


//Iteration
// import java.util.*;
// import java.util.HashMap;
// public class Hashing {
//     public static void main(String[] args) {
//         HashMap<String,Integer> hm = new HashMap<>();

//         hm.put("India",100);
//         hm.put("China",150);
//         hm.put("US",50);
//         hm.put("Nepal",5);

//         Set<String> keys = hm.keySet();
//         System.out.println(keys);

//         for (String k : keys) {
//             System.out.println("key="+k+ ",value="+hm.get(k));
//         }
//     }
// }


//HashMap Implementation
// import java.util.*;
// import java.util.LinkedList;
// import org.w3c.dom.Node;
// public class Hashing {
//     static class HashMap<K,V>{ //generic
//         private class Node{
//             K key;
//             V value;

//             public Node(K key, V value){
//                 this.key = key;
//                 this.value = value;
//             }
//         }
//         private int n;//n
//         private int N;
//         private LinkedList<Node> buckets[]; //N = buckets.length

//         @SuppressWarnings("unchecked")
//         public HashMap(){
//             this.N = 4;
//             this.buckets = new LinkedList[4];
//             for(int i=0; i<4; i++){
//                 this.buckets[i] = new LinkedList<>();
//             }
//         }
//         private int hashFunction(K key){
//             int hc = key.hashCode();
//             return Math.abs(hc) % N;
//         }

//         private int SearchInLL(K key, int bi){
//             LinkedList<Node> ll = buckets[bi];
//             int di = 0;

//             for(int i=0; i<ll.size(); i++){
//                 Node node = ll.get(i);
//                 if(node.key == key){
//                     return di;
//                 }
//                 di++;
//             }

//             return -1;
//         }
//         private void rehash(){
//             LinkedList<Node> oldBuck[] = buckets;
//             buckets = new LinkedList[N*2];
//             N = 2*N;
//             for(int i=0; i<buckets.length; i++){
//                 buckets[i] = new LinkedList<>();
//             }
//             //nodes -> add in bucket
//             for(int i=0; i<oldBuck.length; i++){
//                 LinkedList<Node> ll = oldBuck[i];
//                 for(int j=0; j<ll.size(); j++){
//                     Node node = ll.remove();
//                     put(node.key, node.value);
//                 }
//             }
//         }

//         public void put(K key, V value){ 
//             int bi = hashFunction(key);
//             int di = SearchInLL(key);

//             if(di != -1){
//                 Node node = buckets[bi].get(di);
//                 node.value = value;
//             }else{
//                 buckets[bi].add(new Node(key, value));
//                 n++;
//             }
//             double lambda = (double)n/N;
//             if(lambda > 2.0){
//                 rehash();
//             }
//         }

//         public boolean containsKey(K key){
//             int bi = hashFunction(key);
//             int di = SearchInLL(key);

//             if(di != -1){
//                 return true;
//             }else{
//                 return false;
//             }
//         }

//         public V remove(K key){
//             int bi = hashFunction(key);
//             int di = SearchInLL(key);

//             if(di != -1){
//                 Node node = buckets[bi].remove(di);
//                 n--;
//                 return node.value;
//             }else{
//                 return null;
//             }
//         }

//         public V get(K key){
//             int bi = hashFunction(key);
//             int di = SearchInLL(key);

//             if(di != -1){
//                 Node node = buckets[bi].get(di);
//                 return node.value;
//             }else{
//                 return null;
//             }
//         }

//         public ArrayList<K> keySet(){
//             ArrayList<K> keys = new ArrayList<>();

//             for(int i=0; i<buckets.length; i++){
//                 LinkedList<Node> ll = buckets[i];
//                 for(Node node : ll){
//                     keys.add(node.key);
//                 }
//             }
//             return keys;
//         }
//         public boolean isEmpty(){
//             return n == 0;
//         }
//     }
//     public static void main(String[] args) {
//         HashMap<String, Integer> hm = new HashMap<>();
//         hm.put("India",100);
//         hm.put("China",150);
//         hm.put("US",50);
//         hm.put("Nepal",5);

//         ArrayList<String> keys = hm.keySet();
//         for(String key : keys){
//             System.out.println(key);
//         }
//     }
// }



//LinkedHashMap
// import java.util.*;
// public class Hashing {
//     public static void main(String[] args) {
//          LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
//         lhm.put("India",100);
//         lhm.put("China",150);
//         lhm.put("Us",50);

//         System.out.println(lhm);
//     }
// }


//TreeMap
// import java.util.*;
// public class Hashing {
//     public static void main(String[] args) {
//         TreeMap<String, Integer> tm = new TreeMap<>();
//         tm.put("India",100);
//         tm.put("China",150);
//         tm.put("Us",50);

//         System.out.println(tm);
//     }
// }

//Majority element
// import java.util.*;
// public class Hashing {
//     public static void main(String[] args) {
//         int arr[] = {1,3,2,5,1,3,1,5,1};
//         HashMap<Integer,Integer> map = new HashMap<>();

//         for(Integer num : arr){
//             if(map.containsKey(num)){
//                 map.put(num, map.get(num)+1);
//             }else{
//                 map.put(num,1);
//             }
//         }
//         Set<Integer> keySet = map.keySet();
//         for(Integer key : keySet){
//             if(map.get(key)> arr.length/3){
//                 System.out.println(key);
//             }
//         }
//     }
// }


// import java.util.*;
// public class Hashing {
//     public static void main(String[] args) {
//         int arr[] = {1,3,2,5,1,3,1,5,1};
//         HashMap<Integer,Integer> map = new HashMap<>();

//         for(Integer num : arr){
//             map.put(num, map.getOrDefault(num, 0)+1);
//         }

//         for(Integer key : map.keySet()){
//             if(map.get(key)> arr.length/3){
//                 System.out.println(key);
//             }
//         }
//     }
// }

//valid Anagram
// import java.util.*;
// public class Hashing {
//     public static boolean isAnagram(String s, String t){
//         if(s.length() != t.length()){
//             return false;
//         }
//         HashMap<Character, Integer> map = new HashMap<>();

//         for(int i=0; i<s.length(); i++){
//             char ch = s.charAt(i);
//             map.put(ch, map.getOrDefault(ch,0)+1);
//         }
//         for(int i=0; i<t.length(); i++){
//             char ch = t.charAt(i);
//             if(map.get(ch) != null){
//                 if(map.get(ch) == 1){
//                     map.remove(ch);
//                 }else{
//                     map.put(ch, map.get(ch)-1);
//                 }
//             }else{
//                 return false;
//             }
//         }
//         return map.isEmpty();
//     }
//     public static void main(String[] args) {
//         String s = "race";
//         String t = "care";

//         System.out.print(isAnagram(s, t));
//     }
// }


//HashSet
// import java.util.*;
// public class Hashing {
//     public static void main(String[] args) {
//         HashSet<Integer> set = new HashSet<>();

//         set.add(1);
//         set.add(2);
//         set.add(4);
//         set.add(2);
//         set.add(1);

//         System.out.println(set);

//         // if(set.contains(2)){
//         //     System.out.println("set contains 2");
//         // }
//         // if(set.contains(3)){
//         //     System.out.println("set contains 3");
//         // }

//         // set.remove(2);
//         // if(set.contains(2)){
//         //     System.out.println("set contains 2");
//         // }

//         set.clear();
//         System.out.println(set.size());
//     }
// }


//Iteration on HashSet

// import java.util.HashSet;
// import java.util.Iterator;

// public class Hashing {
//     public static void main(String[] args) {
//         HashSet<String> cities = new HashSet<>();
//         cities.add("Delhi");
//         cities.add("Mumbai");
//         cities.add("Noida");
//         cities.add("Bengaluru");

//         // Iterator it = cities.iterator(); //0(n)
//         // while(it.hasNext()){
//         //     System.out.println(it.next());
//         // }

//         for(String city : cities){
//             System.out.println(city);
//         }
//     }
// }


//LinkedHashSet,TreeSet
// import java.util.*;

// public class Hashing {
//     public static void main(String[] args) {
//         HashSet<String> cities = new HashSet<>();
//         cities.add("Delhi");
//         cities.add("Mumbai");
//         cities.add("Nodia");
//         cities.add("Bengalura");
//         System.out.println(cities);

//         LinkedHashSet<String> lhs = new LinkedHashSet<>();
//         lhs.add("Delhi");
//         lhs.add("Mumbai");
//         lhs.add("Nodia");
//         lhs.add("Bengalura");

//         System.out.println(lhs);

//         TreeSet<String> ts = new TreeSet<>();
//         ts.add("Delhi");
//         ts.add("Mumbai");
//         ts.add("Nodia");
//         ts.add("Bengalura");

//         System.out.println(ts);

//     }
// }

// import java.util.HashMap;
// import java.util.HashSet;
// import java.util.Iterator;

import java.util.HashSet;

///Count Distinct Elements
// import java.util.*;

// public class Hashing {
//     public static void main(String[] args) {
//         int nums[] = {4,3,2,5,6,7,4,3,2,1};

//         HashSet<Integer> set = new HashSet<>();

//         for(Integer num : nums){
//             set.add(num);
//         }
//         System.out.println("ans = "+ set.size());
//     }
// }


//Union & Intersection of 2 arraya
// import java.util.HashMap;
// import java.util.HashSet;
// import java.util.Iterator;
// public class Hashing {
//     public static void main(String[] args) {
//         int arr1[] = {7,3,9};
//         int arr2[] = {6,3,9,2,9,4};

//         HashSet<Integer> set = new HashSet<>();
//         //union
//         for(Integer arr : arr1){
//             set.add(arr);
//         }
//         for(Integer arr : arr2){
//             set.add(arr);
//         }
//         Iterator it = set.iterator();
//         while(it.hasNext()){
//             System.out.println(it.next());
//         }

//         //intersection
//         set.clear();
//         for(Integer arr : arr1){
//             set.add(arr);
//         }
//         int count = 0;
//         for(Integer arr : arr2){
//             if(set.contains(arr)){
//                 count++;
//                 set.remove(arr);
//             }
//         }
//         Iterator itr = set.iterator();
//         while(itr.hasNext()){
//             System.out.println(itr.next());
//         }

//     }
// }


//Find Itinerary from Tickets
// import java.util.*;
// public class Hashing {
//     public static String getStart(HashMap<String, String> tickets){
//         HashMap<String,String> revMap = new HashMap<>();

//         for(String key : tickets.keySet()){
//             revMap.put(tickets.get(key),key);
//         }
//         for(String key : tickets.keySet()){
//             if(!revMap.containsKey(key)){
//                 return key; //starting point
//             }
//         }
//         return null;
//     }
//     public static void main(String[] args) {
//         HashMap<String, String> tickets = new HashMap<>();
//         tickets.put("Chennai","Bengaluru");
//         tickets.put("Munbai","Delhi");
//         tickets.put("Goa","Chennai");
//         tickets.put("Delhi","Goa");

//         String start = getStart(tickets);

//         for(String key : tickets.keySet()){
//             System.out.print("->"+ tickets.get(start));
//             start = tickets.get(start);
//         }
//     }
// }


//Largest Subarray with sum 0
// import java.util.*;
// public class Hashing {
//     public static void main(String[] args) {
//         int arr[] = {15,-2,2,-8,1,7,10,23};

//         HashMap<Integer,Integer> map = new HashMap<>();
//         //(sum, idx)
//         int sum = 0;
//         int len = 0;

//         for(int j=0; j<arr.length; j++){
//             sum += arr[j];
//             if(map.containsKey(sum)){
//                 len = Math.max(len, j-map.get(sum));
//             }else{
//                 map.put(sum,j);
//             }
//         }
//         System.out.println("largest subarray with sum as 0 => "+ len);

//     }
// }


//Subarray sum equal to k
import java.util.*;
public class Hashing {
    public static void main(String[] args) {
        int arr [] = {10,2,-2,-20,10};
        int k = 10;
        HashMap<Integer,Integer> map = new HashMap<>();

        map.put(0,1);

        int sum = 0;
        int ans = 0;

        for(int j=0; j<arr.length; j++){
            sum += arr[j];//sum(j)
            if(map.containsKey(sum-k)){
                ans += map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        System.out.println(ans);
    }
}