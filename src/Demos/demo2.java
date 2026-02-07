package Demos;

public class demo2 {
	public static void main(String[]args) {
		try {
		String str="hello";
		int n=Integer.parseInt(str);
		System.out.println("integer"+n);
		}catch(NumberFormatException e) {
			System.out.println("numberformate error occure");
		}
	}
	

}
