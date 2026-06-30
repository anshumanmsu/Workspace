package com.kodewala.stream.practice1;

import java.util.*;

public class Count {
    public static void main(String args[]) {
        List<String> list = Arrays.asList("Anshuman","Sultan","Durga","Ritesh","Ankit");

      long total=list.stream().filter(w->w.startsWith("A")).count();
      System.out.println(total);
    }
}