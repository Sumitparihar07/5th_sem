package org.example;

public class ReplaceOccurence {
    void main(String args[]){
        int[] arr={2,4,3,2,4,5,2,7};

        int oldVal=2,newVal=100;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==oldVal) arr[i]=newVal;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] +" ");
        }

    }
}
