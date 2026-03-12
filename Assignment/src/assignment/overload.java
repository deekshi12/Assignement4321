package assignment;


	public class overload {
	    void add(int a, int b) {
	        System.out.println(a + b);
	    }

	    void add(int a, int b, int c) {
	        System.out.println(a + b + c);
	    }

	    public static void main(String[] args) {
	        overload obj = new overload();
	        obj.add(2, 3);
	        obj.add(2, 3, 4);
	    }
	}

