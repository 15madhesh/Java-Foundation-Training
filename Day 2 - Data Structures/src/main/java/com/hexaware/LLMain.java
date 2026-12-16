
package com.hexaware;

import java.util.Scanner;

public class LLMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList.insertatend(10);
        LinkedList.insertatend(20);
        LinkedList.insertatend(30);
        LinkedList.insertatend(40);
        LinkedList.insertatend(50);
        int ch = 0;
        do {
            System.out.println("1. Insert at Start");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete at Start");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Position");
            System.out.println("7. Search");
            System.out.println("8. Display");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("Enter value: ");
                    int a = sc.nextInt();
                    LinkedList.insertatstart(a);
                    break;
                case 2:
                    System.out.print("Enter value: ");
                    int b = sc.nextInt();
                    LinkedList.insertatend(b);
                    break;
                case 3:
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();
                    System.out.print("Enter value: ");
                    int val = sc.nextInt();
                    LinkedList.insertatpos(pos, val);
                    break;
                case 4:
                    LinkedList.deleteatstart();
                    break;
                case 5:
                    LinkedList.deleteatend();
                    break;
                case 6:
                    System.out.print("Enter position: ");
                    int p = sc.nextInt();
                    LinkedList.deleteatpos(p);
                    break;
                case 7:
                    System.out.print("Enter value to search: ");
                    int target = sc.nextInt();
                    if (LinkedList.search(target))
                        System.out.println("Element Found");
                    else
                        System.out.println("Element Not Found");
                    break;
                case 8:
                    LinkedList.print();
                    break;
                case 9:
                    System.out.println("Exit.....!!!");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while ( ch != 9);
    }
}
