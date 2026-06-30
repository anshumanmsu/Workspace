package com.kodewala.stringg.practice;

public class ContainsAllStringgMethod {
	
	public static void main(String args[]) {
		
		String s1="kodewala";
		System.out.println(s1.length());//checking length
		
		String s2="kodewala";
		System.out.println(s2.charAt(5));//index 5 par a hoga
		
		String s3="kodewala";
		System.out.println(s1.equals(s3));// true
		
		String s4="KODewala";
		System.out.println(s1.equalsIgnoreCase(s4));//bina bhedbhav compare kro
		
		String s5="kodewala";
		System.out.println(s5.indexOf("w"));//w pr 4 index aayega
		
		String s6="kodewala Ac";
		System.out.println(s6.lastIndexOf("c"));//aakhiri baar c kaun se index pr aaya.space judega
		
		String s7="Kodewala";
		System.out.println(s7.substring(3,6));//3 se 6 tk kaat do..6 ko chood
		
		String s8="kodewala";
		System.out.println(s8.toUpperCase());//upper case me badal do
		
		String s9="KODEWALA";
		System.out.println(s9.toLowerCase());//lower case me kar do
		
		String s10=" kodewala           ";
		System.out.println(s10.trim());// remove blank space
		
		String s11="kodewala";
		System.out.println(s11.replace("k","c" ));//purana replace nya lgao
		
		String s12="kodewala";
		System.out.println(s12.contains("w"));//hai ya nhi
		
		String s13="kodewala";
		System.out.println(s13.startsWith("k"));
		
		String s14="kodewala";
		System.out.println(s14.endsWith("a"));
		
		
		
		
		
		
	}

}
