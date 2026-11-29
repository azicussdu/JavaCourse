package om.introduct.javacourse.classes.day1Rec;

public class Student {
    private long id;
    private String name;
    private int age;
    private double gpa;

    public Student(){

    }

    public void setGpa(double gpa){
        this.gpa = gpa;
    }

    public double getGpa(){
        return gpa;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public long getId(){
        return id;
    }

    public void setId(long id){
        if(id > 0){
            this.id = id;
        }
    }



//    Student(int id){
//        this.id = id;
//    }
}
