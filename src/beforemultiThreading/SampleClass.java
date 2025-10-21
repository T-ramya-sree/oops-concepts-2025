package beforemultiThreading;

public class SampleClass {
    public static void main(String[] args) {
        System.out.println("printing nos in ascending order from 1-10");
        for(int i=1;i<=10;i++){
            System.out.println("i value is:"+i);
        }
        System.out.println("printing nos in descending order from 10-1");
        for(int j=10;j>=1;j--){
            System.out.println("j value is:"+j);
        }
    }
}
