package inheritancedemo;

public class Car extends Vehicle{
	
	private String modelName = "Nissan";

	public static void main(String[] args) {
		
		//Create a object
		Car myCar = new Car();
		
		myCar.honk();
		
		System.out.println(myCar.brand);
		System.out.println(myCar.modelName);	

	}

}
