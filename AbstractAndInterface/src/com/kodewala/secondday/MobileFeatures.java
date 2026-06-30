package com.kodewala.secondday;

interface Features {
    void flashLight();
    void ringTone();
    void screenTouch();
    void hdDisplay();

    default void waterProof() {
        System.out.println("Mobile must be waterproof");
    }
}

class Lava implements Features {

    @Override
    public void flashLight() {
        System.out.println("Lava.flashLight()");
    }

    @Override
    public void ringTone() {
        System.out.println("Lava.ringTone()");
    }

    @Override
    public void screenTouch() {
        System.out.println("Lava.screenTouch()");
    }

    @Override
    public void hdDisplay() {
        System.out.println("Lava.hdDisplay()");
    }
}

class Nokia implements Features {

    @Override
    public void flashLight() {
        System.out.println("Nokia.flashLight()");
    }

    @Override
    public void ringTone() {
        System.out.println("Nokia.ringTone()");
    }

    @Override
    public void screenTouch() {
        System.out.println("Nokia.screenTouch()");
    }

    @Override
    public void hdDisplay() {
        System.out.println("Nokia.hdDisplay()");
    }

   
    @Override
    public void waterProof() {
    	 System.out.println("Nokia is waterproof");
    }
}

public class MobileFeatures {
    public static void main(String[] args) {

        Features lava = new Lava();
        lava.flashLight();
        lava.ringTone();
        lava.screenTouch();
        lava.hdDisplay();
        lava.waterProof(); 

        Features nokia = new Nokia();
        nokia.flashLight();
        nokia.ringTone();
        nokia.screenTouch();
        nokia.hdDisplay();
        nokia.waterProof(); 
    }
}