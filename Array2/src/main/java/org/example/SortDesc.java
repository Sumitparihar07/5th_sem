package org.example;
//Short Array in Descending Order

import java.util.Arrays;
import java.util.Collections;

public class SortDesc {
    static void main(String[] args) {
        Integer[] arr= {8, 4, 3, 6, 7, 22, 44};

        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println("Descending Order: "+ Arrays.toString(arr));
    }

}
