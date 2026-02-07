package Demos;

public class MaxFinder {

	@FunctionalInterface
	interface MathOperation {
	    int operate(int a, int b);
	}
		
	public class LambdaDemo {

	    public static void main(String[] args) {
	        MathOperation addition = (a, b) -> a + b;
	        MathOperation subtraction = (a, b) -> a - b;

	        int x = 10;
	        int y = 5;

	        System.out.println("Addition: " + addition.operate(x, y));
	        System.out.println("Subtraction: " + subtraction.operate(x, y));
	    }
	}

		
	}


