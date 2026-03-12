package assignment;
import java.util.Scanner;
public class largestofthree {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number 1: ");
		int a =sc.nextInt();
		System.out.println("enter number 2: ");
		int b=sc.nextInt();
		System.out.println("enter number 3: ");
		int c=sc.nextInt();
		if(a>b){
			System.out.println("a is largest");
			
		}
		else if(b>c){
			System.out.println(" b is largest");
			
		}
		else {
		System.out.println(" c is largest");	
		}
				
	}

}
