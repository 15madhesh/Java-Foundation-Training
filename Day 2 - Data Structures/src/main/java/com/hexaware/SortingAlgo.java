package com.hexaware;

import java.util.Arrays;

public class SortingAlgo {
    public static void bubblesort(int[] arr){
        int n = arr.length;
        for(int i = 1;i < n - 1;i++){
            boolean swapped = false;
            for(int j = 0;j < n - 1;j++){
                if(arr[j] > arr[j + 1]){
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                    swapped = true;
                }
            }
            System.out.println("Pass "+i+" Array: "+Arrays.toString(arr));
            if(!swapped) break;
        }
    }
    public static void selectionsort(int[] arr){
        int n = arr.length;
        for(int i = 0;i < n - 1;i++){
            int min = arr[i];
            int min_index = i;
            for(int j = i + 1;j < n;j++){
                if(min > arr[j]){
                    min = arr[j];
                    min_index = j;
                }
            }
            int t = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = t;
            System.out.println("Pass "+(i + 1)+" Array: "+Arrays.toString(arr));
        }
    }
    public static void insertsort(int[] arr){
        int n = arr.length;
        for(int i = 1;i < n - 1;i++){
            int key = arr[i];
            int j = i - 1;
            while(j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            System.out.println("Pass "+i+" Array: "+Arrays.toString(arr));
        }
    }
    public static void main(String[] args){
        int[] arr = {42,17,35,8,26};
        bubblesort(arr);
        System.out.println("After Bubble Sort: "+Arrays.toString(arr)+"\n");
        arr = new int[]{42, 17, 35, 8, 26};
        selectionsort(arr);
        System.out.println("After Selection Sort: "+Arrays.toString(arr)+"\n");
        arr = new int[]{42, 17, 35, 8, 26};
        insertsort(arr);
        System.out.println("After Insertion Sort: "+Arrays.toString(arr)+"\n");
    }
}
