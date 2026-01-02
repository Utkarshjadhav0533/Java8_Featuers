package co.prowings.lambda;

interface LambdaInterface {

	public void message();

}


// *******************old apprch (traditional way)***********************

/*
 * public class Lambda1 implements LambdaInterface {
 * 
 * @Override public void message() {
 * 
 * System.out.println("Welcome To Java8 Featuers ");
 * 
 * }
 * 
 * public static void main(String[] args) {
 * 
 * 
 * LambdaInterface l=new Lambda1(); l.message();
 * 
 * 
 * }
 * 
 * }
 */


/*
 * lambda =
 * 1) it is nothing but method or function 
 * 2)No need for explicit parameter types – The compiler infers types from the context.
 * because there is one ability in lamba expression auto identifiers
 * 3)Single parameter can omit parentheses – If there's only one parameter, parentheses are optional.
 * 4) Multiple parameters require parentheses
 * 5)Single statement doesn’t need curly braces ({})
 * 6)Multiple statements need curly braces ({}) and return if applicable.
 * 
 */

//*************** new java8***************************

public class Lambda1 {
	
	public static void main(String[] args) {
		
		LambdaInterface l=() -> System.out.println("Welcome To Lambda Expression");
		l.message();
	}
}


