package com.hexaware;

import java.util.Arrays;

public class Greedydemo {
    public static void first_fit(int learners,int[] capacities){
        int n = capacities.length;
        int[] left = new int[n];
        for(int i = 0;i < n;i++){
            left[i] = capacities[i];
        }
        int[] placed = new int[n];
        while(learners > 0){
            for(int i = 0;i < n;i++){
                if(left[i] > 0){
                    placed[i]++;
                    left[i]--;
                    break;
                }
            }
            learners--;
        }
        System.out.println("Placed: "+ Arrays.toString(placed));
        System.out.println("\nLeft: "+ Arrays.toString(left));
    }
    public static void main(String[] args){
        int[] capacities = {4,3,5};
        first_fit(10, capacities);
    }
}
