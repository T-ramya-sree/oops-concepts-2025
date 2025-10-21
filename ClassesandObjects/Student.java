package ClassesandObjects;

public class Student {
    int id;
    String name;
    String dob;
    String email;
    String grade;



    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dob='" + dob + '\'' +
                ", email='" + email + '\'' +
                ", grade='" + grade + '\'' +
                '}';
    }
    public Student(){

    }

    public Student(int id, String name, String dob, String email, String grade) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.grade = grade;
    }




}
