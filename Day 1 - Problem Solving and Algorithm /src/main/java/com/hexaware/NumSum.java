package com.hexaware;

public class NumSum {
    public static void twosum(int[] arr ,int n){
        int l = arr.length;
        int cnt = 0;
        for(int i = 0;i < l;i++) {
            for (int j = i + 1; j < l; j++) {
                for(int k = j + 1;k < l;k++){
                    if (arr[i] + arr[j] + arr[k] == n) {
                        System.out.println("pair: " + i + "  " + j+"  "+k);
                        cnt++;
                    }
                }
            }
        }
        if(cnt == 0){
            System.out.println("No Pair");
        } else {
            System.out.println("Pair count : "+cnt);
        }
    }
    public static void main(String[] args){
        int[] arr  = {1,2,3,4,6,7,5};
        int n = 10;
        twosum(arr , n);
    }
}
