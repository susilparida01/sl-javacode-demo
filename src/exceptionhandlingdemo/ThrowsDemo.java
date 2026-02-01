package exceptionhandlingdemo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

// The keyword throws is used to declare an exception
// alerts the programmer to the possibility of exception occuring

public class ThrowsDemo {
	
	public static void findFile() throws IOException {
		//Code may produce IOException
		File newFile = new File("test.txt");
		FileInputStream stream = new FileInputStream(newFile);
	}

	public static void main(String[] args) {
		try {
			findFile();
		}
		catch (IOException e) {
			System.out.println(e);
		}

	}

}
