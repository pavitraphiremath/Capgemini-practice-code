package Demos;

import java.util.*;

public class demo {
	public static void main(String[]args) {
		Integer[]arr={5,3,5,6,1};
		Arrays.sort(arr,Collections.reverseOrder());
		for(int x:arr) {
			System.out.print(x+" ");
		}
	}

}
