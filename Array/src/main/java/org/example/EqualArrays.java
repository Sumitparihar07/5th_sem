package org.example;

public class EqualArrays {
    static void main() {
    int[] arr1={1,2,3,4,5,6};
    int[] arr2={1,2,3,4,5,6};

    boolean b=true;
    if(arr1.length!=arr2.length){
        b=false;
    }else{

        for (int i = 0; i < arr1.length; i++) {
            if(arr1[i]!=arr2[i]){
                b=false;
                break;

            }
        }
    }
        if(b==true) System.out.println("arrays are equal");
        else System.out.println("arrays are not equal");

    }


}
