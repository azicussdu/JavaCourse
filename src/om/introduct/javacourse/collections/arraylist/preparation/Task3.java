package om.introduct.javacourse.collections.arraylist.preparation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {

        // N, n integers
        // N = 7
        // list = [2, 4, 1, 6, 5, 8, 9]
        // result = [2, 4, 6, 8, 9]

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> list = new ArrayList<>();
        for(int i=1; i<=n; i++){
            list.add(sc.nextInt());
        }

        List<Integer> result = new ArrayList<>();
        for(int x : list){
            if(result.isEmpty() || x > result.getLast()) {
                result.add(x);
            }
        }

        System.out.println(result);
    }
}
