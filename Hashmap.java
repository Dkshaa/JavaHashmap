import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Hashmap {
    public static void main(String []args){
        HashMap<String,Integer> hmap = new HashMap<>();
        //insertion
        hmap.put("Nepal",250);
        hmap.put("China",150);
        hmap.put("Us",50);

        //search
        if(hmap.containsKey("Nepal")){
            System.out.println("Key is present");
        }else {
            System.out.println("Key is not present");
        }
        //Gives the value of key
        System.out.println(hmap.get("Us")); //50

        System.out.println(hmap.containsKey("India")); //false

        //Iteration in hashmap using entry set
        for(Map.Entry<String,Integer> e: hmap.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());

        }
        //Iteration in hashmap using key set
        Set <String> keys =hmap.keySet();
        for(String key:keys){
            System.out.println(key +" "+ hmap.get(key));
        }



    }



}
