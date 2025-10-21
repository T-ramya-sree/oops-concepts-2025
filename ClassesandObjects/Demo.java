package ClassesandObjects;

public class Demo {
    public int abs=10;
    public static int mno=70;

    public void demo1(){
        abs=400;
        mno=300;
        System.out.println("demo1non static method");
    }
    public static void demo2(){
        mno=300;
        System.out.println("demo2 static method");
    }
}
