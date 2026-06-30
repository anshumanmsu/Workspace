package com.kodewala.finallyy;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Driver {

	public static void main(String[] args) {

		BufferedReader br = null;

		try {

			System.out.println("try start");

			br = new BufferedReader(
					new FileReader("C:\\Users\\DELL\\Documents\\Academic record"));

			String name = args[0];

			System.out.println(name);

			System.out.println("Driver main--try end---");
		}

		catch (ArrayIndexOutOfBoundsException e) {

			e.printStackTrace();

			System.err.println("Name is not provided");
		}

		catch (Exception e) {

			e.printStackTrace();

			System.err.println("some other problems");
		}

		finally {

			try {

				if (br != null) {

					br.close();
				}

			} catch (IOException e) {

				e.printStackTrace();
			}

			System.out.println("Driver finally block");
		}
	}
}