package Demos;

	import java.util.Scanner;
	class Shape {
	    double area() {
	        return 0;
	    }
	}
	class Circle extends Shape {
	    double radius;

	    Circle(double radius) {
	        this.radius = radius;
	    }
	    @Override
	    double area() {
	        return Math.PI * radius * radius;
	    }
	}
	class Rectangle extends Shape {
	    double length, width;

	    Rectangle(double length, double width) {
	        this.length = length;
	        this.width = width;
	    }
	    @Override
	    double area() {
	        return length * width;
	    }
	}
	public class Scenario1 {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter radius: ");
	        Circle c = new Circle(sc.nextDouble());

	        System.out.print("Enter length and width: ");
	        Rectangle r = new Rectangle(sc.nextDouble(), sc.nextDouble());

	        System.out.println("Area of Circle: " + c.area());
	        System.out.println("Area of Rectangle: " + r.area());

	        sc.close();
	    }
	}

	
	//interface A{
	

