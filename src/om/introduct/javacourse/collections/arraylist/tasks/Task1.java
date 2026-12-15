package om.introduct.javacourse.collections.arraylist.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> list = new ArrayList<>();
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            String str = sc.next();
            list.add(str);
        }

        System.out.println(list);
    }
}
