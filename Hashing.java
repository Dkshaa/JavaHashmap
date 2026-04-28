import java.util.HashSet;
import java.util.Iterator;

public class Hashing {
    public static void main(String []args){
        //Creating
        HashSet<Integer> set = new HashSet<>();

        //Insert
        set.add(1);
        set.add(22);
        set.add(1);
        set.add(15);
        set.add(10);

        //search- contains
        if(set.contains(7)){
            System.out.println("set contains");
        }
        //Delete
        set.remove(1);
        if(set.contains(1)){
            System.out.println("Set Contains 1");
        }else{
            System.out.println("Doesnot contain 1");
        }
        //size
        System.out.println("Size of set is "+ set.size());
        System.out.println(set);

        //Iterator
        Iterator it = set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

    }
}
