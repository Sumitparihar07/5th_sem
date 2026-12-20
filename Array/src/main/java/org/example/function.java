package org.example;
import java.util.*;


public class function {

    static int sum(int a,int b){
    return a+b;
    }

    void main(String args[]){
        Scanner sc=new Scanner(System.in);
        function f=new function();
        int a=sc.nextInt();
        int b=sc.nextInt();
        int get=f.sum(a,b);
        System.out.println(get);
    }
}
