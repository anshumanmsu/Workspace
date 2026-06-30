package com.kodewala.markerr.interfacee;

class CountryDetails implements ICountries{
	String countryName;
	String countryLocation;
	long countryGDP;
	
	CountryDetails(String countryName,String countryLocation,long countryGDP){
		this.countryName=countryName;
		this.countryLocation=countryLocation;
		this.countryGDP=countryGDP;
	}
}
	
	class DisplayDetails{
		public void getDetails(Object obj) {
			if(obj instanceof ICountries) {
			CountryDetails c=(CountryDetails) obj;
			System.out.println("Country Name is "+c.countryName);
			System.out.println("Country Location is "+c.countryLocation);
			System.out.println("Country GDP is "+c.countryGDP);
			}else {
				System.err.println("Throws error");
			}
		}
	}


public class Driver4 {
	public static void main(String[] args) {
		CountryDetails detailss=new CountryDetails("India","SouthAsia",5000000000000L);
		DisplayDetails display=new DisplayDetails();
		display.getDetails(detailss);
		
	}
}


