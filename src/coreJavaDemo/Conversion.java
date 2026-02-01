package coreJavaDemo;

public class Conversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte b;
		int i = 231;
		double d = 323.142;
		System.out.println("\nConversion of int to byte");
		//(target-type)value
		b = (byte) i;    // Conversion done from int to byte
		System.out.println("i and b "+ i + " " + b);	
		
		System.out.println("\nConversion of double to int");
		i = (int) d;
		System.out.println("d and i "+ d + " " + i);

	}

}
