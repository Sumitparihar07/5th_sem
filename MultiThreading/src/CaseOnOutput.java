class RunnableExample extends Thread{

    RunnableExample(){
            super("my extending Thread");
        System.out.println("my therad Created"+ this);
        start();
    }

    public void run(){
        try{
            for(int i=0;i<10;i++){
                System.out.println("Printing the count"+ i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("My thread Interrupted");
        }
        System.out.println("My thread run is Over");
    }
}
public class CaseOnOutput extends Thread{
    public static void main(String[] args){
        RunnableExample ex=new RunnableExample();
        try{
        while(ex.isAlive()){
            System.out.println("Main thread will be alive till the" +
                    " child thread is alive");
            Thread.sleep(1500);
        }
        } catch (InterruptedException e) {
            System.out.println("Main Thread Interrupted");
        }
        System.out.println("Main Thread run is Over");
    }
}
