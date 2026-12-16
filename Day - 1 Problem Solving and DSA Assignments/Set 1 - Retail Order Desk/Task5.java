package com.hexaware.set1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task5 {
    public static List<Integer> GAgetcoins(int[] notes,int amount){
        List<Integer> res = new ArrayList<>();
        for(int coin : notes){
            while (amount >= coin) {
                amount -= coin;
                res.add(coin);
            }
        }
        return res;
    }
    public static List<Integer> DPgetcoins(int[] notes,int amount){
        int[] dp = new int[amount + 1];
        int[] coinUsed = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : notes) {
                if (coin <= i && dp[i - coin] + 1 < dp[i]) {
                    dp[i] = dp[i - coin] + 1;
                    coinUsed[i] = coin;
                }
            }
        }
        if (dp[amount] > amount) {
            return new ArrayList<>();
        }
        List<Integer> res = new ArrayList<>();
        while (amount > 0) {
            int coin = coinUsed[amount];
            res.add(coin);
            amount -= coin;
        }
        return res;
    }
    public static void main(String[] args){
        int[] notes = {4 , 3 , 1};
        int amount = 6;
        System.out.println("Greedy Approach Amount : "+amount);
        List<Integer> lt = GAgetcoins(notes , amount);
        System.out.println("Minimum no.of notes needed : "+lt.size());
        System.out.println("Notes : "+lt);

        System.out.println("\nDynamic Programming Amount : "+amount);
        lt = DPgetcoins(notes , amount);
        System.out.println("Minimum no.of notes needed : "+lt.size());
        System.out.println("Notes : "+lt);
    }
}

/** Task - 5 OUPUT
 * Greedy Approach Amount : 6
 * Minimum no.of notes needed : 3
 * Notes : [4, 1, 1]
 *
 * Dynamic Programming Amount : 6
 * Minimum no.of notes needed : 2
 * Notes : [3, 3]
 */