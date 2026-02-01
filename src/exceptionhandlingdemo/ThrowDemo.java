package exceptionhandlingdemo;

// This is to write high quality code, 
// where the error are checked at compile time rather runtime

public class ThrowDemo {
	
	static void demoproc() {
		try {
			throw new NullPointerException("demo");
		} 
		catch (NullPointerException e) {
			System.out.println("Caught inside the demoproc ");
			throw e; // Re-throw the exception
		}
	}

	public static void main(String[] args) {
		try {
			demoproc();
		}
		catch (NullPointerException e) {
			System.out.println("Re-caught exception: " + e);
		}

	}

}
