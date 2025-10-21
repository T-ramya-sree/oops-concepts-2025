package extendsthreadclass;

public class SampleThread extends Thread{
    public SampleThread(){
        start();
    }
    @Override
    public  void run(){
        try{
            System.out.println("printing nos in ascending order from 1-10");
            for(int i=1;i<=10;i++){
                System.out.println("i value is:"+i);
            }
        }catch (Exception e){
            System.out.println("Exception occured:"+e.getMessage());
        }
    }
}
