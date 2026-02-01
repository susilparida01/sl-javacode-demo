package controlStatement;

public class BreakLoopDemo {

	public static void main(String[] args) {
		for (int i =0; i<100; i++) {   // {0,1,2,3,4,5,6,7,8,9,10,11, ....,99}
			if(i == 15) break; //terminate loop if i is 10
			System.out.println("i: " + i);			
		}
		System.out.println("Loop complete...");
	}
}
