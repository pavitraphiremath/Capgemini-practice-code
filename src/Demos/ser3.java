package Demos;

import java.util.Scanner;

public class ser3 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value: ");
		int n=sc.nextInt();
		int odd=1;
		int even=2;
		int sign=1;
		for(int i=1;i<=n;i++) {
			if(i%2!=0) {
				System.out.println(sign*odd+" ");
				odd+=3;
			}else {
				System.out.println(sign*even+" ");
				even+=4;
				
				
			}
			sign=-sign;
		}
		
	}

}
