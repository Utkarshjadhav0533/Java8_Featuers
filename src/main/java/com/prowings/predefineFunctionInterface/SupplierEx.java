package com.prowings.predefineFunctionInterface;

import java.util.Date;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierEx {

	// it return it but does not accept any parameter
	// Used when you need to generate or supply values.
	// Used to generate or supply values (takes no input, returns output).
	// T get();
	// Takes no arguments.
	// Returns a value of type T.
	// used to system related output or predefine default values, random value
	
	
	public void nextInt(int i) {
		
		
	}

	public static void main(String[] args) {
		
		// system related output
		
		Supplier<String> osSupplier = () -> System.getProperty("os.name");

		System.out.println("Operating System: " + osSupplier.get());

		Supplier<Date> s1 = () -> new Date();

		System.out.println("Current Date is: " + s1.get());
		
		
		// default values
		
		Supplier<String> defaultMessage = () -> "Hello, Java!";

		System.out.println(defaultMessage.get());
		
		// random value
		
		 Supplier<Integer> randomNumber = () -> new Random().nextInt(100);  // range of 0 -100
		        
		  System.out.println(randomNumber.get()); 
		  System.out.println(randomNumber.get()); 
		    }
		}


