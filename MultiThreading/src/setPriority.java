
public class setPriority extends Thread{
    public void run(){
        try{
            System.out.println("Name: "+ this.getName());
            System.out.println("Priority= "+ this.getPriority());

        }catch (Exception e){
            System.out.println("Exception Occurd");
        }
    }
    void main(){
        System.out.println("Main Thread Name= "+
                Thread.currentThread().getName());
        setPriority obj= new setPriority();
        obj.setPriority(1);
        obj.start();

    }
}

