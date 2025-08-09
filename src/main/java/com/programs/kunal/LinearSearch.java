package com.programs.kunal;

public class LinearSearch {

    private static void linearSearch1(int[] arr, int target) {
        int index = 0;
        for(int x : arr) {
            if(x == target) {
                System.out.println(target + " present at " + index +" index");
                break;
            }
            index++;
        }
    }

    private static void linearSearch2(int[] arr, int target) {
        boolean flag = false;
       for(int i=0; i<arr.length; i++) {
           if(target == arr[i]) {
               System.out.println(target + " present at " + i +" index");
               flag = true;
               break;
           }
       }
        System.out.println("Element not found");
    }

    public static void main(String[] args) {

        int [] x = {18,12,9,14,77,50};
        int target = 9;
        linearSearch1(x, target);
        linearSearch2(x, target);

    }
}