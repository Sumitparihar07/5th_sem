package org.example;

public class separateElements {
    void main(String []args){

        int[] arr={5,3,2,9,4,7};
        int[] oddElements=new int[arr.length];
        int[] evenElements=new int[arr.length];

        int e=0,o=0;


        for (int i=0;i< arr.length;i++){
            if (arr[i]%2==0){
                evenElements[e]=arr[i];
                e++;
            }
            else {
                oddElements[o]=arr[i];
                o++;
            }
        }
            System.out.print("Even Element Array is :");
        for (int i=0;i< e;i++){
            System.out.print(evenElements[i] +" ");
        }

        System.out.println();

        System.out.print("ODD Element Array is :");
        for (int i=0;i< o;i++){
            System.out.print(oddElements[i] +" ");
        }


    }
}
