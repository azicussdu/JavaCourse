package om.introduct.javacourse.classes.day1B;

public class Main3 {
    public static void main(String[] args) {
//        Student st1 = new Student("Aaaa", 11);
//        Student st2 = new Student("Bbbbb", 22);
//        Student st3 = new Student("Cccc", 33);
//
//        Student[] arr = new Student[3];
//        arr[0] = st1;
//        arr[1] = st2;
//        arr[2] = st3;

        // another way of creation of array of objects

        Student[] arr = {
                new Student("Aaaa", 11),
                new Student("Bbbbb", 22),
                new Student("Cccc", 33)
        };

        for(int i=0; i<arr.length; i++){
            arr[i].introduce();
        }
    }
}







