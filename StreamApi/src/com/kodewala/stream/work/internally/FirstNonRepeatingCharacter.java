package com.kodewala.stream.work.internally;

import java.util.Optional;

public class FirstNonRepeatingCharacter {
	public static void main(String[] args) {
		String word="swiss";
		
		//very imp question interview
Optional<Character>out=word.chars().mapToObj(c->(char)c).filter(ch->word.indexOf(ch)==word.lastIndexOf(ch)).findFirst();
System.out.println(out.get());
	}

}
