package com.langfundamentals.methods;

public class BugTracker{ 
	int bugId;
	String applicationName; 
	String bugTitle;
	String severity;
	String priority;
	String status;
	String assignedDeveloper;
	
     int getBugId(){
		
    	 return bugId;
	} 
     
     String getApplicationName() {
    	 
    	 return applicationName;
     }  
     
     String getBugTitle() {
    	 
    	 return bugTitle;
     } 
     
     String getSeverity() {
    	 
    	 return severity;
     } 
     
     String getPriority() {
    	 
    	 return priority;
     }
     
     String getStatus() {
    	 
    	 return status;
     } 
     
     String getAssignedDeveloper() {
    	 
    	 return assignedDeveloper;
     } 
     
     void assignToDeveloper(int bugid, String developerName) {
    	 if(this.bugId == bugid) {
           this.assignedDeveloper = developerName;
    	 }
     } 
     
     void updateStatus(String newstatus) {
    	 this.status = newstatus;
     } 
     
     void displayBugSummary() {
    	 
    	 System.out.println("Bug ID : "+getBugId()); 
    	 System.out.println("Application Name : "+getApplicationName()); 
    	 System.out.println("Bug Title : "+getBugTitle()); 
    	 System.out.println("Severity : "+getSeverity()); 
    	 System.out.println("Priority : "+getPriority()); 
    	 System.out.println("Status : "+getStatus());
    	 System.out.println("Assigned Developer : "+getAssignedDeveloper());
     }  

 	public static void main(String[] args) {
           
 	   BugTracker b1  =  new BugTracker();
 	   
 	   b1.bugId = 101; 
 	   b1.applicationName = "Banking Application";
 	   b1.bugTitle = "Login button not working";
 	   b1.severity = "High";
 	   b1.priority = "High";
 	   b1.status = "Open";
 	   b1.assignedDeveloper = "Not Assigned";
 	   
 	   System.out.println("--------Initial bug Details----------"); 
 	   b1.displayBugSummary();
 	   
 	   b1.assignToDeveloper(101,"Vinnu"); 
 	   
 	   System.out.println(); 
 	   
 	   System.out.println("-------Update Bug Details---------"); 
 	   b1.displayBugSummary();
 	} 
     
     
}
