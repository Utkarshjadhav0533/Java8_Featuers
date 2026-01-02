package com.prowings.predefineFunctionInterface;

import java.util.function.Consumer;

public class ConsumerEx {
	
	// use i have pass one parameter but do not have return it
	// Used for performing actions like printing, logging, etc.
	// Used for performing an action (takes input but returns nothing).
	// void accept(T t);
	// Takes one argument (T t).
	// Does not return anything (void).

	
	public static void main(String[] args) {
		
	Consumer<Integer> printInteger= e -> System.out.println(e);
	printInteger.accept(50);
	
	Consumer<String> printString= e -> System.out.println(e);
	printString.accept("Sushant");
	}
}
