package com.kodewala.markerr.interfacee;


// 2. The Storing Class (The Blueprint)
class SchoolHistory implements ISchoolDetails {
    String schoolName;
    String schoolAddress;
    long schoolPrice;
    boolean schoolExists;
    
    SchoolHistory(String schoolName, String schoolAddress, long schoolPrice, boolean schoolExists){
        this.schoolName = schoolName;
        this.schoolAddress = schoolAddress;
        this.schoolPrice = schoolPrice;
        this.schoolExists = schoolExists;
    }
} // <--- FIX 1: The class must end right here!

// 3. The Implementing Class (The Processing Machine)
class SchoolInfo {
    public void info(Object obj) {
        if(obj instanceof ISchoolDetails) {
            
            // You successfully took off the generic Object blindfold!
            SchoolHistory schoolhistory = (SchoolHistory) obj;
            
            // FIX 2: Use the lowercase 'schoolhistory' object, not the uppercase Class!
            System.out.println("School Name: " + schoolhistory.schoolName);
            System.out.println("School Address: " + schoolhistory.schoolAddress);
            System.out.println("School Price: " + schoolhistory.schoolPrice);
            System.out.println("School Exists: " + schoolhistory.schoolExists);
            
        } else {
            System.err.println("Not printable: Object does not have ISchoolDetails marker.");
        }
    }
}

// 4. The Driver Class
public class Driver2 {
    public static void main(String[] args) {
        
        // Build the data object
        SchoolHistory history = new SchoolHistory("St.Xavier", "Mahuwariya road", 2000000, true);
        
        // Build the printing machine
        SchoolInfo s = new SchoolInfo();
        
        // Pass the object to the machine
        s.info(history);
    }
}