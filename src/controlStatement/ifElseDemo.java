package controlStatement;

import java.util.Scanner;

public class ifElseDemo {

	public static void main(String[] args) {
		int month;
		Scanner in = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		month = in.nextInt();
		in.close();
		System.out.println("Value of month = " + month);
		
		String season;
		
		if (month == 12 || month == 1 || month ==2)
			season = "Winter";
		else if (month == 3 || month == 4 || month == 5)
			season = "Summer";
		else if (month == 6 || month == 7 || month == 8)
			season = "Rainy";
		else if (month == 9 || month == 10 || month == 11)
			season = "Spring";
		else
			season = "Not falling under any season";
		
		System.out.println("The season in month " + month + " is: " + season);

	}

}
