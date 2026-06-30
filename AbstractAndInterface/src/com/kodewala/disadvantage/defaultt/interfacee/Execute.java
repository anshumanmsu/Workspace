package com.kodewala.disadvantage.defaultt.interfacee;

interface MobileFeatures
{
    void hdDisplay();
    void screenTouch();
    void waterProof();

    // Common functionality
    public static void goodSpeakers(String brand)
    {
        System.out.println(brand + "highquality speakers");
    }
}

class Lava implements MobileFeatures
{
    @Override
    public void hdDisplay()
    {
        System.out.println("Lava.hdDisplay()");
    }

    @Override
    public void screenTouch()
    {
        System.out.println("Lava.screenTouch()");
    }

    @Override
    public void waterProof()
    {
        System.out.println("Lava.waterProof()");
    }

    public void useSpeakers()
    {
        MobileFeatures.goodSpeakers("Lava"); // common method used
    }
}

class Nokia implements MobileFeatures
{
    @Override
    public void hdDisplay() {
        System.out.println("Nokia.hdDisplay()");
    }

    @Override
    public void screenTouch() {
        System.out.println("Nokia.screenTouch()");
    }

    @Override
    public void waterProof() {
        System.out.println("Nokia.waterProof()");
    }

    public void useSpeakers()
    {
        MobileFeatures.goodSpeakers("Nokia"); // same logic reused
    }
}

public class Execute {
    public static void main(String[] args) {

        Lava lava = new Lava();
        lava.hdDisplay();
        lava.useSpeakers();

       

        Nokia nokia = new Nokia();
        nokia.screenTouch();
        nokia.useSpeakers();


        // Direct static call (no object needed)
        MobileFeatures.goodSpeakers("Generic Mobile");
    }
}