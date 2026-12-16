package com.hexaware;

import java.util.HashMap;
import java.util.Map;

public class FibonacciDP {
    public static int fibtable(int n){
        if(n < 2) return n;
        int[] arr = new int[n];
        arr[0] = 0;
        arr[1] = 1;
        for(int i = 2;i < n;i++){
            arr[i] = arr[i - 1] + arr[i - 2];
        }
        return arr[n - 1];
    }
    public static int fib(int n){
        if(n < 2){
            return n;
        }
        return fib(n - 1) + fib(n - 2);

    }
    public static void main(String[] args){
        for(int i = 0;i <= 10;i++) {
            System.out.print(fibtable(i)+"   ");
        }
    }
}
