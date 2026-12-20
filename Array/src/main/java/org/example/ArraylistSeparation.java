package org.example;

import java.util.ArrayList;

public class ArraylistSeparation {
    static void main(String[] args) {
        int [] arr={7,4,3,2,5,6,8,88};

        ArrayList<Integer> even=new ArrayList<>();
        ArrayList<Integer> odd=new ArrayList<>();

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even.add(arr[i]);
            }
            else{
                odd.add(arr[i]);
            }
        }
        System.out.println(even);
        System.out.println(odd);
    }
}
