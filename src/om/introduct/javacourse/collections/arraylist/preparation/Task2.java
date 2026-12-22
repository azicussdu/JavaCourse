package om.introduct.javacourse.collections.arraylist.preparation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {

        // N, n - integers
        // n = 6
        // [2, 5, 3, 7, 7, 4]

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> list = new ArrayList<>();
        for(int i=1; i<=n; i++){
            list.add(sc.nextInt());
        }

        boolean found = false;
        for(int i=0; i<list.size()-1; i++){
            if(list.get(i).equals(list.get(i+1))){
                found = true;
                break;
            }
        }

        System.out.println(found);

    }
}
