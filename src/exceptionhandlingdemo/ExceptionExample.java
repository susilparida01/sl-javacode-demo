package exceptionhandlingdemo;

public class ExceptionExample {

	public static void main(String[] args) {
				
		try {
			int a[] =new int[5];
			a[5] = 30 / 0;
		}
		catch (ArithmeticException e) {
			System.out.println(e);
			System.out.println("Arithmetic Exception occurs");
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
			System.out.println("ArrayIndexOutOfBounds Exception occurs ");
			
		}
		catch(Exception e) {
			System.out.println(e);
			System.out.println("Parent exception occurs");
		}
		finally {
			System.out.println("Rest of the code");
		}
	}

}
