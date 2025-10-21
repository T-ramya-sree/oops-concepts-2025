package ClassesandObjects;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.id=123;
        student1.name="Ajay";
        student1.email="ajay123@gmail.com";
        student1.dob="12/12/2010";
        student1.grade="10th grade";
        System.out.println("student1 details"+student1);

        Student student2=new Student(123,"vijay","vijay567@gmail.com","12/12/2011","9th grade");
        System.out.println("student2 dtails:"+student2);


        //static and non static
        Demo d1=new Demo();
    }
}