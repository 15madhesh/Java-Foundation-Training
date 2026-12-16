package com.hexaware;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayInsertion {
    public static void insertpos(int[] arr ,int pos , int val){
        for(int i = arr.length - 1;i >= pos;i--){
            arr[i] = arr[i - 1];
        }
        arr[pos] = val;
    }
    public static void delete(int[] arr,int pos){
        for(int i = pos;i < arr.length - 1;i++){
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = 0;
    }
    public static void main(String[] args){
        int[] arr = new int[6];
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i < arr.length - 1;i++) arr[i] = sc.nextInt();
        int val = 108;
        int inpos = 2;
        insertpos(arr, inpos , val);
        System.out.println("Insert pos : "+inpos+"  Value: "+val+"  Array : "+Arrays.toString(arr));
        int delpos = 1;
        delete(arr, delpos);
        System.out.println("Delete pos : "+delpos+"  Array : "+Arrays.toString(arr));
    }
}
