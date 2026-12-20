package org.example;

import java.util.Arrays;
public class SecondLargest {
    static void main(String[] args) {
        SecondLargest sec=new SecondLargest();
        sec.ByLarge();
        sec.bysort();
    }

    void bysort(){
        int[] arr={2,4,5,7,12,23,45,56,32,54,76,87};
        Arrays.sort(arr);
        for (int i = arr.length-2; i < arr.length-1; i++) {
            System.out.println("Second Largest Number is: "+arr[i]);
        }

    }
    void ByLarge(){
        int[] arr={2,4,5,7,12,23,45,56,32,54,76,87,82,90};
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>largest) {
                secondlargest=largest;
                largest=arr[i];
            }else if (arr[i]>secondlargest && arr[i]!=largest){
                secondlargest=arr[i];
            }
        }
        System.out.println("Second Largest Number in Array is : "+ secondlargest);

    }
}
