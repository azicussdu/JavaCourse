package om.introduct.javacourse.collections.arraylist;

import java.util.ArrayList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30); // [10, 20, 30]

        list1.add(1, 50); // [10, 50, 20, 30]
        list1.set(2, 60); // [10, 50, 60, 30]
        list1.add(60); // [10, 50, 60, 30, 60]

        // remove all 60 values
        while(list1.contains(60)){
            list1.remove(Integer.valueOf(60));
        }

        System.out.println(list1); // [10, 50, 30]

        list1.removeFirst();
        list1.removeLast();

        System.out.println(list1); // [50]

        list1.addFirst(100);

        System.out.println(list1); // [100, 50]

//        System.out.println(arr[1]); // give me value with index = 1
        System.out.println(list1.get(1));

        // give me index of a value = 100
        System.out.println(list1.indexOf(100));

        // ----------------------

        List<String> list2 = new ArrayList<>();

    }
}







