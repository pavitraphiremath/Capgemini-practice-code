package Demos;
import java.util.*;
public class demo5 {
	public static void main(String[] args) {
		List<Integer>n=new ArrayList<>();
		n.add(10);
		n.add(20);
		n.add(-5);
		n.add(-1);
		n.add(-30);
		n.removeIf(x->x<0);
		System.out.println("positive number"+n);
		
		
		

}
}