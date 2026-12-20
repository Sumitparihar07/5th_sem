package org.example;

public class OddEven {
    static void main(String[] args) {
        int[] arr={37,5,3,5,67,78,55,6,5,6,7,8,8,966,3,2};
        int evenCount=0,oddCount=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0) evenCount++;
            else oddCount++;
        }
        System.out.println("Even number =" + evenCount);
        System.out.println("odd number =" + oddCount);
    }
}
