package om.introduct.javacourse.collections.arraylist.preparation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {

        // n, N integers
        // read X
        // find where to insert X
        // X  should have neighbors, where both less than X

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> list = new ArrayList<>();
        for(int i=1; i<=n; i++){
            list.add(sc.nextInt());
        }

        int x = sc.nextInt();

        boolean inserted = false;
        for(int i=0; i<list.size()-1; i++){
            if(list.get(i) < x && list.get(i+1) < x){
                list.add(i+1, x);
                inserted = true;
                break;
            }
        }

        if(!inserted){
            list.add(x);
        }

        System.out.println(list);

    }
}
