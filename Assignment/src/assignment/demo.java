package assignment;


	class Demo {
	    void show(int a) { // overloading
	        System.out.println("One param");
	    }

	    void show(int a, int b) {
	        System.out.println("Two params");
	    }
	}

	class Demo2 extends Demo {
	    void show(int a) { // overriding
	        System.out.println("Overridden method");
	    }
public class demo{
	    public static void main(String[] args) {
	        Demo2 d = new Demo2();
	        d.show(10);
	        d.show(10, 20);
	    }
	}
}
