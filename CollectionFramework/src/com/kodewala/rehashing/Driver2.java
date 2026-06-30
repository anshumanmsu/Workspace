package com.kodewala.rehashing;

import java.util.HashSet;

class City {

    String name;

    City(String name) {
        this.name = name;
    }

    @Override
    public int hashCode() {
        return 100; 
    }

}

public class Driver2 {

    public static void main(String[] args) {

        HashSet<City> set = new HashSet<>(64);

        set.add(new City("Blr"));
        set.add(new City("Che"));
        set.add(new City("Kol"));
        set.add(new City("Chi"));
        set.add(new City("Mum"));
        set.add(new City("Sln"));
        set.add(new City("Lko"));
        set.add(new City("Pyg"));
  

        System.out.println(set);

        set.add(new City("Viz"));

        System.out.println(set);
    }
}