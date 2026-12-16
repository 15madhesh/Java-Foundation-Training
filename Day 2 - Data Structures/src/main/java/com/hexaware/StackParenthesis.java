package com.hexaware;

import java.util.Scanner;

class stackpara {
    char[] names;
    int top = -1;
    int size;
    stackpara(int size){
        this.size = size;
        names = new char[size];
    }
    void push(char name){
        if(isfull()){
            System.out.println("Stack overflow");
            return;
        }
        names[++top] = name;
    }
    char pop(){
        if(isempty()){
            System.out.println("Stack is Empty");
            return ' ';
        }
        return names[top--];
    }
    boolean isempty(){
        if(top == -1) return true;
        return false;
    }
    boolean isfull(){
        if(top == size) return true;
        return false;
    }
}

public class StackParenthesis {
    public static boolean is_valid(stackpara st,String para){
        for(char ch : para.toCharArray()){
            if(ch == '{' || ch == '[' || ch == '(') {
                st.push(ch);
            } else {
                if(st.isempty()){
                    return false;
                }
                char c = st.pop();
                if((c != '{' && ch == '}') || (c != '[' && ch == ']') || (c != '(' && ch == ')')){
                    return false;
                }
            }
        }
        return st.isempty();
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String para = sc.next();
        stackpara st = new stackpara(para.length());
        System.out.println("Parenthesis Validation: "+is_valid(st, para));
    }
}
