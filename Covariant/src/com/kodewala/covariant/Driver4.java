package com.kodewala.covariant;

class Country {

    Country getCountryList(String name) {
        System.out.println("Countries List");
        return new Country();
    }
}

class RiverInCountry extends Country {

    @Override
    Country getCountryList(String list) {
        System.out.println("River List");
        return new Country();
    }
}

public class Driver4 {

    public static void main(String[] args) {

        RiverInCountry r = new RiverInCountry();

        r.getCountryList("India");
    }
}