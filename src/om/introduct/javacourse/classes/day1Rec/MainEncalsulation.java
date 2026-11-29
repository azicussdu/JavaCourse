package om.introduct.javacourse.classes.day1Rec;

public class MainEncalsulation {
    public static void main(String[] args) {
        Student st1 = new Student();
        st1.setId(1); // instead of st1.id = 1;
        System.out.println(st1.getId()); // S.o.p(st1.id)
    }
}
