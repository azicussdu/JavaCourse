package om.introduct.javacourse.collections.sets;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetTest1 {
    public static void main(String[] args) {

//        List<String> names = new ArrayList<>(List.of("Maryam", "Aya", "Afnan", "Maryam", "Aya"));
//        Set<String> uniqueNames = new HashSet<>(names);
//
//        System.out.println(names);
//
////        uniqueNames.addAll(names);
//
////        for(String n : names){
////            uniqueNames.add(n);
////        }
//
//        System.out.println(uniqueNames);


        Set<String> set1 = new HashSet<>(List.of("java", "c++", "python"));
        Set<String> set2 = new HashSet<>(List.of("java", "c#", "golang", "python"));


        // union of 2 sets
//        set1.addAll(set2);
//        System.out.println(set1);

        // intersection of 2 sets
//        set1.retainAll(set2);
//        System.out.println(set1);

        //difference of 2 sets
//        set1.removeAll(set2);
//        System.out.println(set1);

//        set2.removeAll(set1);
//        System.out.println(set2);

        // #12



    }
}








