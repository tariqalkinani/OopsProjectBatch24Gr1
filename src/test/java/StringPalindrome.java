package org.example.codingtask2;

import java.util.Scanner;

//Check if a String is Palindrome: Determine whether a given string is a palindrome,
//which means it reads the same forwards and backward. For example, "madam" is a
//palindrome
public class StringPalindrome {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String input = scanner.nextLine();
        String reversed = new StringBuilder(input).reverse().toString();

        if (input.equalsIgnoreCase(reversed)) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }

    }
}

