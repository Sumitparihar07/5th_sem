class hi extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Hii");
            try{
                Thread.sleep(500);

            } catch (InterruptedException e) {
                System.out.println("Exception catched");
            }
        }
    }

}
public class threading {
    void main(){
        hi h1=new hi();
        hi h2=new hi();
        h1.start();
        h2.start();
    }
}
