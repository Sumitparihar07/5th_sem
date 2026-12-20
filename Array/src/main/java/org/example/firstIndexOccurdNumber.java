package org.example;

public class firstIndexOccurdNumber {
    static void main() {
        int[] arr={3,5,2,4,6,7,4,8,9};
        int key=4;
        int lastIndex=-1;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==key){
                lastIndex=i;


            }
        }
        System.out.println(lastIndex);
    }
}
