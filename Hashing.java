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
import java.util.*;
import java.util.HashMap;
public class Hashing {
    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();

        hm.put("India",100);
        hm.put("China",150);
        hm.put("US",50);
        hm.put("Nepal",5);

        Set<String> keys = hm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("key="+k+ ",value="+hm.get(k));
        }
    }
}
