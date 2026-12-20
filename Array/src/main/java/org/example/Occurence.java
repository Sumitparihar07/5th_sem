package org.example;
import java.util.*;

public class Occurence {
    void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int[] arr={22,2,3,4,5,2,3,6,7,2,3,6,2,6,9,};
        int findKey=sc.nextInt();
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==findKey) {
                count++;
            }
        }
        System.out.println(count);
    }
}
