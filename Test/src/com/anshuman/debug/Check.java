package com.anshuman.debug;

class Check {
    public static void main(String[] args) 
    {
        String s1="hello";
        String s2="hi";
        String s3=s1+s2;
        String s4=s3.intern();
        System.out.println(s3==s4);
    }
}