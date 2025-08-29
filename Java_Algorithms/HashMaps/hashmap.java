package HashMaps;
import java.util.HashMap;
public class hashmap {
    public static void main(String[] args)
    {
        //hashmaps have unique keys but can have duplicate values
        HashMap<String, Double> map = new HashMap<String, Double>();

        //place items in the store hashmap
        map.put("apple", 0.50);
        map.put("orange", 0.75);
        map.put("banana", 0.25);



        // System.out.println(map);

        //we can use get to get the value of an item using the key as param
        // System.out.print(map.get("banana"));

        //can remove an element
        // map.remove("banana");
        System.out.println(map.containsKey("banana"));

        // chack if an item exists in the map
        
    }
}
