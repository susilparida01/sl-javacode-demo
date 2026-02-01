package oopsconceptdemo;

public class JavaConstructors {
	
	int x;    // Create a class attributes
	
	//Create a class constructor
	public JavaConstructors() {
		x = 7; // set the initial value
	}

	public static void main(String[] args) {
		// create an object
		JavaConstructors myObj = new JavaConstructors(); 
		System.out.println(myObj.x);
	}

}
