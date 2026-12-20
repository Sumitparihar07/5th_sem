package org.example;

public class ContainNumber {
    void main(String args[]) {
        int[] arr = {2, 4, 3, 2, 4, 5, 2, 7};
        int key=3;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
           if(arr[i]==key) {
               found=true;
               break;
           }

        }
        System.out.println(found);
    }
}
