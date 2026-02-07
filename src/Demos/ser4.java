package Demos;

import java.util.Scanner;

public class ser4 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = sc.nextInt();

        int term = 1;
        int increment = 4;

        for (int i = 1; i <= N; i++) {
            System.out.print(term + " ");
            term = term + increment;
            increment = increment + 2;
        }
    }
}
