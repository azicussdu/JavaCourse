package om.introduct.javacourse.collections;

public class Main2 {
    public static void main(String[] args) {
        doPrint(5);
    }

    public static void doPrint(int n){
        System.out.println(n);
        if(n >= 1){
            doPrint(n-1);
        }
    }
}


