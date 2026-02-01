package oopsconceptdemo;

public class JavaThisDemo {
	int x;
	String name;
	
	public JavaThisDemo(int x, String name) {
		this.x = x;	// it refers to the class variable x
		this.name = name;
	}

	public static void main(String[] args) {
		//Creating a class object and passing the values int, string
		JavaThisDemo myObj = new JavaThisDemo(5,"susil");
		System.out.println("Print x: " + myObj.x);
		System.out.println("Print name: " + myObj.name);

	}

}
