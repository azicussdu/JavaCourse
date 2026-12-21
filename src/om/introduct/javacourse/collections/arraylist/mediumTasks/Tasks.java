package om.introduct.javacourse.collections.arraylist.mediumTasks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Tasks {
    public static void main(String[] args) {

        // #1

//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        List<String> names = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            names.add(sc.next());
//        }
//
//        // ["one", "two", "three"]
//
//        Collections.reverse(names); // ["three", "two", "one"]
//        System.out.println(names);

//        // #2
//
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        List<String> names = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            names.add(sc.next());
//        }
//
//        List<String> uniqueNames = new ArrayList<>();
//
//        for(String nm : names) {
//            if(!uniqueNames.contains(nm)){
//                uniqueNames.add(nm);
//            }
//        }
//
//        System.out.println(uniqueNames);

//        // #3
//
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        List<String> names = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            names.add(sc.next());
//        }
//
//        int k = sc.nextInt();
//
//        List<String> filteredNames = new ArrayList<>();
//
//        for(String nm : names){
//            if(nm.length() > k){
//                filteredNames.add(nm);
//            }
//        }
//
//        System.out.println(filteredNames);

//        // #4
//
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        List<String> names = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            names.add(sc.next());
//        }
//
//        int ii = sc.nextInt();
//        int jj = sc.nextInt();
//
//        if((ii >= 0 && ii < names.size()) && (jj >= 0 && jj < names.size())){
//            Collections.swap(names, ii, jj);
//            System.out.println(names);
//        } else {
//            System.out.println("Invalid index");
//        }

        // #5

//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        List<String> names = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            names.add(sc.next());
//        }
//
//        String targetName = sc.next();
//        int count = 0;
//
//        while(names.contains(targetName)){
//            names.remove(targetName);
//            count++;
//        }
//
//        System.out.println("Removed: " + count);
//        System.out.println(names);


//        // #6
//
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        List<String> names = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            names.add(sc.next());
//        }
//
//        String targetName = sc.next();
//
//        int first = names.indexOf(targetName);
//        int last = names.lastIndexOf(targetName);
//
//        if(first == -1){
//            System.out.println("Not found");
//        } else {
//            System.out.println(first + " " + last);
//        }


//        // #7
//
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        List<String> names = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            names.add(sc.next());
//        }
//
//        Collections.sort(names, (a, b) -> {
//            if(a.length() != b.length()){
//                return a.length() - b.length();
//            } else {
//                return a.compareTo(b);
//            }
//        });
//
//        System.out.println(names);


//        // #8
//
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        List<Integer> nums1 = new ArrayList<>();
//        for(int i=1; i<=n; i++){
//            nums1.add(sc.nextInt());
//        }
//
//        int m = sc.nextInt();
//        List<Integer> nums2 = new ArrayList<>();
//        for(int i=1; i<=m; i++){
//            nums2.add(sc.nextInt());
//        }
//
//        List<Integer> result = new ArrayList<>();
//
//        for(Integer x : nums1){
//            if(!result.contains(x)){
//                result.add(x);
//            }
//        }
//
//        for(Integer x : nums2){
//            if(!result.contains(x)){
//                result.add(x);
//            }
//        }
//
//        Collections.sort(result);
//
//        System.out.println(result);


//        // #9
//
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        List<Integer> nums = new ArrayList<>();
//        for(int i=0; i<n; i++){
//            nums.add(sc.nextInt());
//        }
//
//        int max = nums.getFirst();
//        for(int x : nums){
//            if(x > max){
//                max = x;
//            }
//        }
//
//        while(nums.contains(max)){
//            nums.remove(Integer.valueOf(max));
//        }
//
//        if(nums.isEmpty()){
//            System.out.println("NONE");
//        } else {
//            int max2 = nums.getFirst();
//            for(int x : nums){
//                if(x > max2){
//                    max2 = x;
//                }
//            }
//
//            System.out.println(max2);
//        }


        //        #10

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Integer> nums1 = new ArrayList<>();
        for(int i=1; i<=n; i++){
            nums1.add(sc.nextInt());
        }

        int m = sc.nextInt();
        List<Integer> nums2 = new ArrayList<>();
        for(int i=1; i<=m; i++){
            nums2.add(sc.nextInt());
        }

        List<Integer> shared = new ArrayList<>();

        for(Integer num : nums1){
            if(nums2.contains(num) && !shared.contains(num)){
                shared.add(num);
            }
        }

        Collections.sort(shared);
        System.out.println(shared);

    }
}









