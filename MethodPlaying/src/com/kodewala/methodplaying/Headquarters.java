package com.kodewala.methodplaying;



class SecurityClearance {

    public static void checkAccess(String agentName, int level) {

        if (level < 5) {
            System.out.println("Welcome, Agent " + agentName +
                               ". Top Secret Access Granted.");
        } else {
            System.out.println("Access Denied for Agent " + agentName + ".");
        }
    }
}

public class Headquarters {

    public static void main(String[] args) {

        String agentName = args[0];

        int level = Integer.parseInt(args[1]);

        SecurityClearance.checkAccess(agentName, level);
    }
}