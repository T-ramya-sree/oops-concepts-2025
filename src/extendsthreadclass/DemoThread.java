package extendsthreadclass;

public class DemoThread extends Thread{
    public DemoThread() {
    start();
    }
    @Override
    public  void run() {
        try {
            System.out.println("printing nos in descending order from 10-1");
            for (int j = 10; j >= 1; j--) {
                System.out.println("j value is:" + j);
                Thread.sleep(1);

            }
        } catch (Exception e) {
            System.out.println("exception occured:" + e.getMessage());
        }
    }
}
