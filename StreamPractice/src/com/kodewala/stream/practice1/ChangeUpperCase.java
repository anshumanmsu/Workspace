package com.kodewala.stream.practice1;

import java.util.Arrays;
import java.util.List;

public class ChangeUpperCase {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("Anshuman","Sultan","Ritesh","alok","RAju");
		
		names.stream().map(w->w.toUpperCase()).forEach(name->System.out.println(name));
	}

}
