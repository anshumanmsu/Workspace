package com.kodewala.markerr.interfacee;

class RiverName implements IRivers{
	String name;
	String location;
	boolean clean;
	
	
	RiverName(String name,String location,boolean clean){
		this.name=name;
		this.location=location;
		this.clean=clean;
		
	}}
class PrintRiverDetails{
	void getRiverDetails(Object obj){
		if(obj instanceof IRivers ) {
			RiverName rivername=(RiverName) obj;
			
			System.out.println(rivername.name);
			System.out.println(rivername.location);
			System.out.println(rivername.clean);
		}
		else {
			System.err.println("Not Printable");
		}
	}
}

public class RiverExecuter {
	public static void main(String[] args) {
		RiverName r=new RiverName("Ganga","Uttarakhand",false);
		PrintRiverDetails p=new PrintRiverDetails();
		p.getRiverDetails(r);
	}

}
