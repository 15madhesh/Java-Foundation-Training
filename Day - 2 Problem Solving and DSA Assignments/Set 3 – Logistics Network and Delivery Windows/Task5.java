package com.hexaware.set3;

public class Task5 {

    static boolean isPalindrome(String route) {
        route = route.replace("->", " ");
        route = route.replaceAll("[,|/]+", " ");
        route = route.trim();
        String[] hubs = route.split("\\s+");
        int left = 0;
        int right = hubs.length - 1;
        while (left < right) {
            if (!hubs[left].equalsIgnoreCase(hubs[right])) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {

        String route1 = "H1 -> H2 -> H3 -> H2 -> H1";
        String route2 = "H1 -> H2 -> H3 -> H4 -> H1";
        System.out.println("Route 1: " + route1);
        System.out.println("Palindrome: " + isPalindrome(route1));
        System.out.println("\nRoute 2: " + route2);
        System.out.println("Palindrome: " + isPalindrome(route2));
    }
}


OUTPUT:

Route 1: H1 -> H2 -> H3 -> H2 -> H1
Palindrome: true

Route 2: H1 -> H2 -> H3 -> H4 -> H1
Palindrome: false


Two Pointers compares the first and last hub codes.
equalsIgnoreCase() ignores uppercase and lowercase differences.
If both values match, move left forward and right backward.
If any pair does not match, it is not a palindrome.
