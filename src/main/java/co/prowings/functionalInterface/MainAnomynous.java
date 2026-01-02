package co.prowings.functionalInterface;

public class MainAnomynous {
	
	public static void main(String[] args) {
		
		
		
		// no need to implementation class only create Anomynous class(No name)
		
		Anomynous a=new Anomynous() {
			
			@Override
			public void show() {
				
				System.out.println("this is my Anomynous class");
				
			}
		};
		
		a.show();
		
		
		Anomynous b=new Anomynous() {
			
			@Override
			public void show() {
				
				System.out.println("this is my second Anomynous class");
			}
		};
		
		b.show();
	}
	
	
	

	

}
