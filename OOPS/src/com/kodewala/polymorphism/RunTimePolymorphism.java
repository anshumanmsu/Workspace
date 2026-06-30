package com.kodewala.polymorphism;

class AudioSystem {
    void musicSound() {
        System.out.println("Breeze sound");
    }
}

class VideoSystem extends AudioSystem {    
    @Override
    void musicSound() {
        System.out.println("Desi Music");
    }
}

public class RunTimePolymorphism {    
    public static void main(String[] args) {      
        AudioSystem audioSystem = new VideoSystem();
        audioSystem.musicSound(); 
    }
}