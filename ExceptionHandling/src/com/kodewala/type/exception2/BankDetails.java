package com.kodewala.type.exception2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BankDetails {

    public static void main(String[] args) {

        BankDetails bd = new BankDetails();
        bd.getBankDetails();
    }

    public void getBankDetails() {

        String allBankDetails =
                "C:\\Users\\DELL\\Documents\\Eclipse Program\\ExceptionHandling\\src\\com\\kodewala\\type\\exception2\\BankDetailss.txt";

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader(allBankDetails));

            String line;

            while ((line = br.readLine()) != null) {

                String lineArr[] = line.split(",");

                String bank = lineArr[2];

                if (bank.equals("Axis Bank")) {

                    System.out.println(line);
                }
            }

            br.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }}