package com.prowings.predefineFunctionInterface;

import java.util.function.BiPredicate;

public class BiPredicateEx {
	
	// It takes two arguments (T, U) and returns boolean (true/false).
	//  boolean test(T t, U u)

	

	    public static void main(String[] args) {
	        BiPredicate<Integer, Integer> isSumEven = (a, b) -> (a + b) % 2 == 0;

	        System.out.println(isSumEven.test(2, 4));  
	        System.out.println(isSumEven.test(3, 5));  
	        System.out.println(isSumEven.test(1, 2));  
	    }
	}


