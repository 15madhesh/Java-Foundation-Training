package com.hexaware;

import java.util.Scanner;

public class StackNamesReverse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Stack st = new Stack(n);
        for(int i = 0;i < n;i++){
            st.push(sc.next());
        }
        String res = "";
        while(!st.isempty()){
            res = res + st.pop() + " ";
        }
        System.out.println("Reverse Order :  "+res);
    }
}
