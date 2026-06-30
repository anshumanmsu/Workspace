package com.kodewala.type.exception2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class NameRead {

    public static void main(String[] args) {

        NameRead nr = new NameRead();
        nr.readName();
    }

    public void readName() {

        String nameFile =
                "C:\\Users\\DELL\\Documents\\Eclipse Program\\ExceptionHandling\\src\\com\\kodewala\\type\\exception2\\name.txt";

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader(nameFile));

            String line;

            while ((line = br.readLine()) != null) {

                String lineArr[] = line.split(",");

                String name = lineArr[1];

                if (name.equals("Anshuman")) {

                    System.out.println(line);
                }
            }

            br.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}