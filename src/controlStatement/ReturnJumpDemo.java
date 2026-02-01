package controlStatement;

public class ReturnJumpDemo {

	public static void main(String[] args) {
		boolean t = true;
		System.out.println("Before the return");
		if(t) return;  // return to the caller
		System.out.println("After the return");

	}
	
}
