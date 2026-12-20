package om.introduct.javacourse.collections.sets;

import java.util.*;

public class Tasks1 {
    public static void main(String[] args) {

        // #3
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        Set<String> emails = new HashSet<>();
//        for(int i=1; i<=n; i++){
//            String email = sc.next();
//
//            if(emails.add(email)){
//                System.out.println("Added: " + email);
//            } else {
//                System.out.println("Duplicate: " + email);
//            }
//        }

//        // #4
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        Set<String> words = new HashSet<>();
//        for(int i=1; i<=n; i++){
//            words.add(sc.next());
//        }
//
//        String word = sc.next();
//
//        if(words.remove(word)){
//            System.out.println("REMOVED");
//        } else {
//            System.out.println("NOT FOUND");
//        }
//
//        System.out.println(words.size());

//        // #6
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        Set<String> words = new HashSet<>();
//        for(int i=1; i<=n; i++){
//            words.add(sc.next());
//        }
//
//        List<String> list = new ArrayList<>(words);
//        Collections.sort(list);
//
//        for(String s : list){
//            System.out.println(s);
//        }


//        // #8
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        Set<Integer> numbers = new HashSet<>();
//        for(int i=1; i<=n; i++){
//            int x = sc.nextInt();
//            if(x % 2 == 0){
//                numbers.add(x);
//            }
//        }
//
//        System.out.println(numbers.size());

//        // #8
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        Set<String> groupA = new HashSet<>();
//        for(int i=1; i<=n; i++){
//            String whatever = sc.next();
//            groupA.add(whatever);
//        }
//
//        int m = sc.nextInt();
//
//        Set<String> groupB = new HashSet<>();
//        for(int i=1; i<=m; i++){
//            String whatever = sc.next();
//            groupB.add(whatever);
//        }
//
//        groupA.addAll(groupB);
//        List<String> list = new ArrayList<>(groupA);
//        Collections.sort(list);
//
//        if(list.isEmpty()){
//            System.out.println("EMPTY");
//        }
//
//        for(String s : list){
//            System.out.println(s);
//        }


        // #12

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Set<String> s1 = new HashSet<>();
        for(int i=1; i<=n; i++){
            s1.add(sc.next());
        }

        int m = sc.nextInt();
        Set<String> s2 = new HashSet<>();
        for(int i=1; i<=m; i++){
            s2.add(sc.next());
        }

        Set<String> s3 = new HashSet<>(s1);
        s3.retainAll(s2);

        s1.addAll(s2);
        s1.removeAll(s3);

        List<String> list = new ArrayList<>(s1);
        Collections.sort(list);

        for(String s : list){
            System.out.println(s);
        }

        if(list.isEmpty()){
            System.out.println("EMPTY");
        }

    }
}







