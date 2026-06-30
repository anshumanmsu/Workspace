package com.kodewala.type.exception2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileName {

    public void readFile() {

        String fileName =
                "C:/Users/DELL/Documents/Eclipse Program/ExceptionHandling/src/com/kodewala/type/exception2/Details.csv";

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {

                String lineArr[] = line.split(",");

                String city = lineArr[2];

                if (city.equals("Bangalore")) {

                    System.out.println(line);
                }
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
        
        public static void main(String[] args)
        {

            FileName f = new FileName();

            f.readFile();
        
    }
   
}