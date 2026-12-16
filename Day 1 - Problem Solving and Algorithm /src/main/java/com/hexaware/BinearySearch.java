package com.hexaware;

public class BinearySearch {
    public static int binarysearch(int[] arr,int target){
        int left = 0;
        int right = arr.length - 1;
        while(left <= right){
            int mid = (left + right) / 2;
            if(arr[mid] == target){
                return mid;
            } else if(arr[mid] < target){
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        System.out.println(binarysearch(new int[]{10,20,30,35,40,50,60} , 50));
    }
}
