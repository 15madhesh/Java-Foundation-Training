package com.hexaware;

import java.util.Scanner;

public class LLMain {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0;i < n;i++){
            LinkedList.insertatend(sc.nextInt());
        }
        System.out.println("Insert At End : ");
        LinkedList.print();
        LinkedList.insertatstart(5);
        System.out.println("\nInsert At beginning : ");
        LinkedList.print();
        int target = 10;
        System.out.println("Target "+target+" Found: "+LinkedList.search(target));
        int pos = 3;
        int val = 18;
        LinkedList.insertatpos(pos, val);
        System.out.println("Position "+pos+" New inserted Value "+val+" LinkedList :  ");
        LinkedList.print();
    }
}
