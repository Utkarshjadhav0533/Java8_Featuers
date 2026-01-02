package com.prowings.optionalClass;

import java.util.Optional;

public class OPtionalMethods {
	
	
	public static void main(String[] args) {
		
		// 1.  isPresent() – Checks if a value is present.
		
		Optional<String> optional = Optional.of("Java 8");
		System.out.println(optional.isPresent()); // true
		
		// 2. ifPresent(Consumer<T>) – Executes a lambda if a value is present.
		
		Optional<String> optional1 = Optional.of("Hello");
		optional1.ifPresent(value -> System.out.println(value.toUpperCase())); // HELLO
		
		// 3. get() – Retrieves the value if present, otherwise throws NoSuchElementException.
		
		// 4. orElse(T other) – Returns the value if present, otherwise returns a default value.

		Optional<String> optional2 = Optional.empty();
		System.out.println(optional2.orElse("Default Value")); // Default Value
		
		// 5. orElseGet(Supplier<T>) – Returns the value if present, otherwise invokes a supplier function.
		
		Optional<String> optional3 = Optional.empty();
		System.out.println(optional3.orElseGet(() -> "Generated Value")); // Generated Value
		
		// 6. orElseThrow(Supplier<Exception>) – Returns the value if present, otherwise throws an exception.
		
		Optional<String> optional4 = Optional.empty();
		System.out.println(optional4.orElseThrow(() -> new RuntimeException("No value found!"))); // Throws Exception
		
		
	}



}
