package com.multigenesys.test2;

public class NumberPattern {
	public static void main(String[] args) {

        int rows = 5;

        for (int i = 1; i <= rows; i++) {

            // print spaces
            for (int j = i; j < rows; j++) {
                System.out.print("  ");
            }

            // print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // print decreasing numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }

}


