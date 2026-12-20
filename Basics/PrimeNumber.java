package org.example;

import java.util.*;

public class PrimeNumber {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter A number :");
        int n=sc.nextInt();
        boolean b=false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0) {
                b=true;
                break;
            }
        }
        if(b==false) System.out.println("number is prime Number");
        else System.out.println("number is Not Prime Number");
    }
}
