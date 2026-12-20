package org.example;

public class Minimum {
    void main(String args[]){
        int [] arr={2,3,4,5,6,7,8,12,34,56,67,56,78};
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min) min=arr[i];
        }
        System.out.println(min);
    }
}
