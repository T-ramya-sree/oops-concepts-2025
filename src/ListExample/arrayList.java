package ListExample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class arrayList {
    public static void main(String[] args) {
        List<Integer> list1=new ArrayList<>();
        //add
        list1.add(25);
        list1.add(34);
        list1.add(25);
        list1.add(42);
        list1.add(null);
        System.out.println("list1:"+list1);
        //remove
        list1.remove(4);
        System.out.println("list1 elements"+list1);
        //search
        System.out.println("list1 3rd element:"+list1.get(2));
        //size
        System.out.println(list1.size());
        //sorting
        Collections.sort(list1);
        //traverse





    }
}
