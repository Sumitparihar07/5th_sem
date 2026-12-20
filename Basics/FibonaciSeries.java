gitpackage org.example;

public class FibonaciSeries {
    static void main(String[] args) {
        int start=0;
        int second=1;
        int next;
        while(start<=100){
            next=start+second;
            System.out.print(start);
            start=second;
            second=next;
        }
    }
}
