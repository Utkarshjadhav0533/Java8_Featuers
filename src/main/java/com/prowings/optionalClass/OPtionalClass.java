package com.prowings.optionalClass;

import java.util.Optional;

public class OPtionalClass {

	// optional class is specially used to null check and avoids nullpointer
	// Exception
	// The Optional<T> class in Java 8 is a container object that may or may not
	// contain a non-null value.
	// It helps to avoid NullPointerException by providing methods to check the
	// presence of a value and handle cases when a value is absent.


	
	 
	public static void main(String[] args) {

		// old way
		
	//	1 st example
		
	
	  String s = null;
	  
	  if (s == null)
	  
	  System.out.println("null Object");
	  
	  else
	  
	  System.out.println("length is: " + s.length());
	 
		
		// 2nd example
	
		
		  String[] stri=new String[10]; 
		  String lowerCaseString = stri[5].toLowerCase();
		  System.out.println(lowerCaseString);
		 
		
		System.out.println("-----------------------------------------------------------");
		
		
		
		// create optional class instance ways
		
		// 1.Optional.of(value)
		//  Creates an Optional with a non-null value.
		//  Throws NullPointerException if the value is null.
		
		Optional<String> optional = Optional.of("Java 8");
		System.out.println(optional.get()); // Output: Java 8
		
		// Avoid using Optional.of() with null values:
		Optional<String> optional1 = Optional.of(null); // Throws NullPointerException

		
		// 2.Optional.ofNullable(value) (This method is safe to use with potentially null values.)
		//  If the value is non-null, returns Optional containing the value.
		//	If the value is null, returns an empty Optional.
		
		Optional<String> optional2 = Optional.ofNullable("Hello");
		System.out.println(optional1.isPresent()); // Output: true

		Optional<String> optional3 = Optional.ofNullable(null);
		System.out.println(optional2.isPresent()); // Output: false

		
		// 3.Optional.empty() (Use this when you explicitly want to return an empty Optional.)
		// Creates an empty Optional instance.
		
		Optional<String> emptyOptional = Optional.empty();
		System.out.println(emptyOptional.isPresent()); // Output: false
		
		//When to Use Each Method?
		//		Method					    When to Use	                                            Null Handling
		// Optional.of(value)  	        When value is guaranteed to be non-null	                Throws NullPointerException if null
		// Optional.ofNullable(value)	When value might be null	                            Returns empty Optional if null
		// Optional.empty()	            When you want to explicitly return an empty Optional	Always returns an empty instance

		// using optional class
			String[] str=new String[10]; 
			str[5]="Java Ootional class example";
			Optional<String> checkNull=Optional.ofNullable(str[5]);
			if(checkNull.isPresent()) {
		  String lowerCaseStrings = str[5].toLowerCase();
		  System.out.println(lowerCaseStrings);
			}
			else
				
		System.out.println("String value");
	}
}

