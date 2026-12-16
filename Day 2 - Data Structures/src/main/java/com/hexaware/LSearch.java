package com.hexaware;

public class LSearch {
    public static void main(String[] args){
        int arr[] = {115,104,130,101,120};
        int n = arr.length;
        int key = 101;
        int i = 0;
        for(i = 0;i < n;i++){
            if(arr[i] == key){
                System.out.println("Element found at index : "+i);
                break;
            }
        }
        if(i == n){
            System.out.println("Element not found!");
        }
    }
}
