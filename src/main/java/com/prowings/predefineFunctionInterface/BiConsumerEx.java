package com.prowings.predefineFunctionInterface;

import java.util.function.BiConsumer;

public class BiConsumerEx {
	
	// It takes two arguments (T, U) and does not return anything (void).
	//	void accept(T t, U u)

	public static void main(String[] args) {
		
		
		        BiConsumer<String, Integer> printDetails = (name, age) -> 
		            System.out.println(name + " is " + age + " years old.");

		        printDetails.accept("John", 25);  
		        printDetails.accept("Alice", 30); 
		    }
		

	}

