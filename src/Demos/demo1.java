package Demos;


	interface A {
	    void showA();
	}

	interface B {
	    void showB();
	}

	class C implements A, B {
	    public void showA() {
	        System.out.println("Method from A");
	    }

	    public void showB() {
	        System.out.println("Method from B");
	    }

	    public static void main(String[] args) {
	        C obj = new C();
	        obj.showA();
	        obj.showB();
	    }
	}


