package com.codegnan.javaapp05022026.mathematics;

public class Division {
	//Greeting greeting = new Greeting();
	Greeting greeting;
	
	public int divide(int num1, int num2) {
		System.out.println("divide started");
		
		int result = 0;
		
		try {
			result = num1 / num2;
			try {
				greeting.hi();
			}  catch (NullPointerException nullPointerException) {
				nullPointerException.printStackTrace();
			}	
			System.out.println("1st value / 2nd value = " + result);
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		}
		
		System.out.println("divide ended");
		
		return result;
	}
	
	/*public int divide(int num1, int num2) {
		System.out.println("divide started");
		
		int result = 0;
		
		try {
			result = num1 / num2;
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		} 
		
		try {
			greeting.hi();
			greeting.hello(); 
		} catch (NullPointerException nullPointerException) {
			nullPointerException.printStackTrace();
		}
		System.out.println("1st value / 2nd value = " + result);
		
		System.out.println("divide ended");
		
		return result;
	}*/
	
	/*public int divide(int num1, int num2) {
		System.out.println("divide started");
		
		int result = 0;
		
		try {
			result = num1 / num2;
			
			greeting.hi();
			greeting.hello();
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		} catch (NullPointerException nullPointerException) {
			nullPointerException.printStackTrace();
		}
		System.out.println("1st value / 2nd value = " + result);
		
		System.out.println("divide ended");
		
		return result;
	}*/
	
	/*public int divide(int num1, int num2, int num3, int num4) {
		System.out.println("divide started");
		
		int result1 = 0, result2 = 0;
		System.out.println("1st value = " + num1);
		System.out.println("2nd value = " + num2);
		try {
			result1 = num1 / num2;
			result2 = num3 / num4;
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		}
		System.out.println("1st value / 2nd value = " + result1);
		
		System.out.println("3rd value = " + num3);
		System.out.println("4th value = " + num4);
		System.out.println("3rd value / 4th value = " + result2);
		
		System.out.println("divide ended");
		
		return result1;
	}*/
	
	/*public int divide(int[] numbers) {
		System.out.println("divide started");
		
		int result = 0;
		try {
			result = numbers[0] / numbers[1];
			
			System.out.println("1st value = " + numbers[0]);
			System.out.println("2nd value = " + numbers[1]);
			System.out.println("1st value / 2nd value = " + result);
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		} catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
			arrayIndexOutOfBoundsException.printStackTrace();
		}
		
		System.out.println("divide ended");
		
		return result;
	}*/
	
	/*public int divide(int num1, int num2, int num3, int num4) {
		System.out.println("divide started");
		
		int result = 0;
		System.out.println("1st value = " + num1);
		System.out.println("2nd value = " + num2);
		try {
			result = num1 / num2;
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		}
		System.out.println("1st value / 2nd value = " + result);
		
		System.out.println("3rd value = " + num3);
		System.out.println("4th value = " + num4);
		try {
			result = num3 / num4;
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		}
		System.out.println("3rd value / 4th value = " + result);
		
		System.out.println("divide ended");
		
		return result;
	}*/
	
	/*public int divide(int num1, int num2, int num3, int num4) {
		int result = 0;
		
		try {
			System.out.println("divide started");		
			
			System.out.println("1st value = " + num1);
			System.out.println("2nd value = " + num2);
			result = num1 / num2;
			System.out.println("1st value / 2nd value = " + result);
		
			System.out.println("3rd value = " + num3);
			System.out.println("4th value = " + num4);
			result = num3 / num4;
			System.out.println("3rd value / 4th value = " + result);
			
			System.out.println("divide ended");
		} catch (ArithmeticException arithmeticException) {
			arithmeticException.printStackTrace();
		}
		
		return result;
	}*/
}