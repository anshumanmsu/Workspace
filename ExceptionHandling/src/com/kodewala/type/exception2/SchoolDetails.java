package com.kodewala.type.exception2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SchoolDetails {
	public static void main(String[] args) {
		
	}
	
	public void getSchoolDetails() {
		String detailsSch="/ExceptionHandling/src/com/kodewala/type/exception2/School.txt";
		try {
		
		BufferedReader br =new BufferedReader((new FileReader(detailsSch)));
		
		String line;
		
		while((line=br.readLine()) !=null) {
			String lineArr[] =line.split(",");
			
			String city=lineArr[2];
			
			if(city.equals("Banglore")) {
				System.out.println(line);
			}
		}
	}
		catch(IOException e) {
			e.printStackTrace();
		}

}}
