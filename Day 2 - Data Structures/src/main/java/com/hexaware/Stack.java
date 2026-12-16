package com.hexaware;

public class Stack {
    String[] names;
    int top = -1;
    int size;
    Stack(int size){
        this.size = size;
        names = new String[size];
    }
    void push(String name){
        if(isfull()){
            System.out.println("Stack overflow");
            return;
        }
        names[++top] = name;
    }
    String pop(){
        if(isempty()){
            System.out.println("Stack is Empty");
            return " ";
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
