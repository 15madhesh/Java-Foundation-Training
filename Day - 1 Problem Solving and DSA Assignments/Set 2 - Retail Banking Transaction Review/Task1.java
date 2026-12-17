package com.hexaware.set2;

public class Task1 {
    public static int LinearSearch(int[] arr,int key){
        int comp = 0;
        for(int i = 0;i < arr.length;i++){
            comp++;
            if(arr[i] == key){
                return comp;
            }
        }
        return comp;
    }
    public static int BinarySearch(int[] arr,int key){
        int comp = 0;
        int low = 0;
        int high = arr.length - 1;
        while(low <= high){
            comp++;
            int mid = (low + high) / 2;
            if(arr[mid] == key){
                return comp;
            } else if(arr[mid] < key){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return comp;
    }
    public static void main(String[] args){
        int[] arr = {101,102,103,104,105,106,107,108,109,110};
        String[] cases = {"Best","Average","Worst","Not found"};
        int[] targets = {105, 108, 110, 115};
        System.out.println("TargetID    Case    Linear Search Comparisons      " +
                "Binary Search Comparisons");
        for(int i = 0;i < 4;i++){
            System.out.println(targets[i]+"         "+cases[i]+"            "+LinearSearch(arr, targets[i])
            +"                          "+BinarySearch(arr, targets[i]));
        }
    }
}

/**
 * Task - 1 OUTPUT
 *
 * TargetID    Case         Linear Search Comparisons      Binary Search Comparisons
 * 105         Best                 5                           1
 * 108         Average              8                           2
 * 110         Worst                10                          4
 * 115         Not found            10                          4
 *
 * Algorithm	    Best	        Average	        Worst
 * Linear Search	O(1)	        O(n)	        O(n)
 * Binary Search	O(1)	        O(log n)	    O(log n)
 *
 * Binary search is more efficient than linear search for sorted transaction IDs because
 * it eliminates half of the remaining search elements in every iteration.
 * Linear search checks elements sequentially, whereas binary search uses divide and conquer.
 */
