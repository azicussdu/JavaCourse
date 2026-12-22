package om.introduct.javacourse.collections.arraylist.preparation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        // N, n - names
        // name1 and name2
        // add shortest add to the beginning
        // add longest add to the end

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<String> list = new ArrayList<>();
        for(int i=0; i<n; i++){
            list.add(sc.next());
        }

        String name1 = sc.next();
        String name2 = sc.next();

        if(name1.length() > name2.length()){
            list.add(0, name2);
            list.add(name1);
        } else {
            list.add(0, name1);
            list.add(name2);
        }

        System.out.println(list);

    }
}
