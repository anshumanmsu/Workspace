package com.kodewala.markerr.interfacee;


// Class implementing marker interface
class BloodReport implements IReportPrintable {
    int reportNumber;
    String status;
    String findings;

    public BloodReport(int reportNumber, String status, String findings) {
        this.reportNumber = reportNumber;
        this.status = status;
        this.findings = findings;
    }
}

// Processing class
class ReportProcess {
    public void printReport(Object obj) {
        if (obj instanceof IReportPrintable) {
            BloodReport bloodReport = (BloodReport) obj;

            System.out.println("Report Number: " + bloodReport.reportNumber);
            System.out.println("Status: " + bloodReport.status);
            System.out.println("Findings: " + bloodReport.findings);
        } else {
            System.err.println("Report data is not Printable");
        }
    }
}

// Driver class
public class Driver {
    public static void main(String[] args) {

        BloodReport report = new BloodReport(101, "Normal", "All values within range");

        ReportProcess process = new ReportProcess();

        process.printReport(report);     // ✅ Printable
        process.printReport("Hello");    // ❌ Not Printable
    }
}