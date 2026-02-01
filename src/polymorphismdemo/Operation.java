package polymorphismdemo;

public class Operation {
	
	static int add(int a, int b) {
		return a+b;
	}
	
	static int add(int a, int b, int c) {
		return a+b+c;
	}
	

	public static void main(String[] args) {
		System.out.println(add(12,13));
		System.out.println(add(12,13,15));

	}

}
