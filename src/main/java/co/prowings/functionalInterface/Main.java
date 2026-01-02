package co.prowings.functionalInterface;

public class Main  {

	public static void main(String[] args) {
		
		FunctionInterface2 f= n -> n * n;
		
		int ans = f.squre(8);
		System.out.println("\n Squre is : "+ans);
		
		
	}
}
