package org.example;
//Sort Array in Ascending Order

import java.util.*;
import java.util.Arrays;

public class SortAsc {
    static void main(String[] args) {
        int[] arr={2,4,3,7,5,6};
        Arrays.sort(arr);
        System.out.println("Ascending Sorted Array: "+ Arrays.toString(arr));
    }
}
