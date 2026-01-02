package co.prowings.functionalInterface;

interface FunctionalInterface1 {

	public void add(int a ,int b);
	
	//int length(String str);
	
	// public void add(double a ,double b);  // error because functional interface contain only one abstract method
	

}


// *******************old apprch (traditional way)***********************


/*
 * public class FunctionalInterface implements FunctionalInterface1 {
 * 
 * @Override public void add(int a, int b) {
 * 
 * System.out.println("Addition is : "+(a+b));
 * 
 * }
 * 
 * public static void main(String[] args) {
 * 
 * 
 * FunctionalInterface1 l=new FunctionalInterface(); l.add(50 , 47);
 * 
 * 
 * }
 * 
 * }
 */



//*************** new java8***************************


  public class FunctionalInterface {
  
  public static void main(String[] args) {
  
  FunctionalInterface1 l=(a,b) -> System.out.println("Addition is : "+(a+b));
  
  l.add(87 ,98);
  
	/*
	 * FunctionalInterface1 l=(str) -> str.length(); 
	 * int i = l.length("uj");
	 * System.out.println(i);
	 */
  } }
 

