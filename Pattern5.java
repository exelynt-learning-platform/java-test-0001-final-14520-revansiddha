package com.multigenesys.test5;

public class Pattern5 {
	public static void main(String[] args) {

        int num = 1;
        int rows = 5;

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }

            System.out.println();
        }
    }

}


