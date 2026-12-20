package org.example;

public class CopyArray {
    static void main(String[] args) {
        int[] arr={45,37,277,839,368,378,357};
        int n=arr.length;
        int[] CloneArr=arr.clone();

        for(int i=0;i<n;i++){
            System.out.print(CloneArr[i] +" ");
        }
    }
}
