package com.kodewala.markerr.interfacee;



// 2. The Data Class
class HospitalDetails implements IHospital {
    String hospitalAddress;
    String hospitalName;
    long hospitalValue;
    boolean hospitalExists;
    
    HospitalDetails(String hospitalAddress, String hospitalName, long hospitalValue, boolean hospitalExists) {
        this.hospitalAddress = hospitalAddress;
        this.hospitalName = hospitalName;
        this.hospitalValue = hospitalValue;
        this.hospitalExists = hospitalExists;
    }
} // <--- FIX 1: Closing bracket moved here!

// 3. The Processing Class
class HospitalInfo {
    void infohospital(Object obj) {
        if(obj instanceof IHospital) {
            HospitalDetails hospitaldetails = (HospitalDetails) obj;
            
            // FIX 2: Added "hospitaldetails." before the variables
            System.out.println("Hospital Address is " + hospitaldetails.hospitalAddress);
            System.out.println("Hospital Name is " + hospitaldetails.hospitalName);
            System.out.println("Hospital Value is " + hospitaldetails.hospitalValue);
            System.out.println("Hospital Exists " + hospitaldetails.hospitalExists);
        } else {
            System.err.println("Not Printable");
        }
    }
}

// 4. The Driver Class
public class Driver3 {
    public static void main(String[] args) {
        
        // FIX 3: Added 'L' to the end of the massive number
        HospitalDetails h = new HospitalDetails("Sultanpur", "Navjeevan", 20000000000L, true);
        
        HospitalInfo info = new HospitalInfo();
        info.infohospital(h);
    }
}