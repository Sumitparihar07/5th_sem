package org.example;

import java.util.Arrays;

public class MergeArray {
    static void main() {

        int[] arr={1,9,3};
        int[] arr2={4,8,6};

        int[] mergedArray=new int[arr.length+arr2.length];

        for (int i = 0; i < arr.length; i++) {
            mergedArray[i]=arr[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            mergedArray[arr.length+i]=arr2[i];

        }
        System.out.println("meregd Array=" + Arrays.toString(mergedArray));
    }
}
