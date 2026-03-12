package assignment;


	class Animal{
		void sound() {
			System.out.println("animal makes sound");
		}
	}
class Dog extends Animal{
	void bark() {
		System.out.println(" dog barks");
	}
	
public class Inheritance{
public static void main(String args[]) {
	Dog d=new Dog();
	d.sound();
	d.bark();
}

}
}
