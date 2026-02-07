package Demos;

import java.util.Scanner;

public class ser2 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int n;
		System.out.println("Enter the value");
		n=sc.nextInt();
		int a=1;
		int b=1;
		for(int i=0;i<=n;i++) {
			System.out.println(a+" ");
			int c=a+b;
			a=b;
			b=c;
			
		}
		
		
	}

}
