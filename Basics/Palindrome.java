package org.example;
import java.util.*;

public class Palindrome {
    static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int reverse=0;
        for(int i=1;i<=n;i++){
            int remain=n%10;
            reverse=(reverse*10)+remain;
            n=n/10;
        }
        System.out.println(reverse);

    }
}

