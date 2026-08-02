import java.util.*;
class Aadhar_project 
{
	//States
	
	public String name;
	private String address;
	private long aadharNo;
	private long contact;
	private char gender;
	
	public Aadhar_project(String name, String address,
                          long aadharNo, long contact, char gender)
    {
        this.name = name;
        this.address = address;
        this.aadharNo = aadharNo;
        this.contact = contact;
        this.gender = gender;
    }
	
	
	//getter methods
	
	public String getName(){
		return name;
	}
	
	public String getAddress(){
		return address;
	}
	
	public long getAadhar_no(){
		return aadharNo;
	}
	
	public long getContact(){
		return contact;
	}
	
	public char getGender(){
		return gender;
	}
	
	
	//setter methods
	
	public void setName(String name){
		this.name = name;
	}
	
	public void setAddress(String address){
		this.address = address;
	}
	
	public void setContact(long contact){
		this.contact = contact;
	}
	
	public void setGender(char gender){
		this.gender = gender;
	}

}





public class AadharUser
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) throws Exception{
		
		Aadhar_project a = new Aadhar_project("Mickey" , "Chennai" , 123456789012L , 9876543210L , 'M'); //creates a new object of the Aadhar_project class in heap memory, 
																											//calls its constructor, and stores the object's reference (address) in the reference variable a.
		
		boolean flag = true;
		
		while(flag){
			
			System.out.println("\t\t\t--------Welcome to Aadhar Portal---------");
	
			System.out.println("\t\t\t1.Get Info \n\t\t\t2.Set Info \n\t\t\t3.Exit");
	
			System.out.print("\t\t\tEnter your choice here:");
			int choice = sc.nextInt();
			
			switch (choice)
			{
			case 1 -> {
				
				System.out.println("\t\t\t-----Get Info Page-----");
				System.out.println("\t\t\t---- Aadhar Details ----");
				
				System.out.println("\t\t\tName : " + a.getName());
				System.out.println("\t\t\tAddress : " + a.getAddress());
				System.out.println("\t\t\tAadhar number : " + a.getAadhar_no());
				System.out.println("\t\t\tContact : " + a.getContact());
				System.out.println("\t\t\tGender : " + a.getGender());
				System.out.println("\t\t\t_______________________________________");
				
			}//Getter
			
						
			case 2 -> {
				
				
								
				System.out.print("\t\t\tEnter registered Contact number:");
				long User_Contact = sc.nextLong();
				
				if(User_Contact == a.getContact()){
					
					int sys_otp = (int)(Math.random()*9999+9999);
					System.out.println("\t\t\tEnter Otp:" + sys_otp);
					System.out.print("\t\t\tEnter Otp Here:");
					int user_otp = sc.nextInt();
					
					if(user_otp == sys_otp){
						
						System.out.println("\t\t\tProcessing........");
						Thread.sleep(2000);
						System.out.println("\t\t\tVerification success...!");
						
						boolean setterflag = true;
						
						while(setterflag){
							
							System.out.println("\t\t\t---Setter Info Page---");
							System.out.println("\t\t\t1.Name \n\t\t\t2.Address \n\t\t\t3.Contact \n\t\t\t4.Gender \n\t\t\t5.Exit");
							System.out.print("\t\t\tEnter your choice here:");
							int input = sc.nextInt();
							
							switch (input)
							{
							case 1 -> {
								
								System.out.print("\t\t\tEnter new Name:" );
								a.setName(sc.next());
								
								System.out.println("\t\t\tProcessing.....");
								Thread.sleep(2000);
								System.out.println("Name Updated Successfully.");
								
							}//name
							
							case 2 -> {
								
								System.out.print("\t\t\tEnter new Address:");
								a.setAddress(sc.next());
								
								System.out.println("\t\t\tProcessing.....");
								Thread.sleep(2000);
								System.out.println("Address Updated Successfully.");
								
							}//address
							
							case 3 -> {
								
								System.out.print("\t\t\tEnter new Contact:");
								a.setContact(sc.nextLong());
								
								System.out.println("\t\t\tProcessing.....");
								Thread.sleep(2000);
								System.out.println("Contact Updated Successfully.");
								
								}//contact
							
							case 4 -> {
								
								System.out.print("\t\t\tEnter new Gender:");
								a.setGender(sc.next().charAt(0));
								
								System.out.println("\t\t\tProcessing.....");
								Thread.sleep(2000);
								System.out.println("Gender Updated Successfully.");
								
							}//gender
							
							case 5 -> {setterflag = false;
							System.out.println("Redirecting to previous page....");
							Thread.sleep(3000);
							
							}
							
							default -> {
								System.out.println("\t\t\tInvalid choice....!");
								System.out.println("\t\t\tTry again.....");
							}
							
						}//switch
						
					}//while
					}
					
					else{
						System.out.println("\t\t\tInvalid Otp..!");
					}	
					
				}
				
				else{
					System.out.println("\t\t\tInvalid contact number entered...!");
				}
				
				
			}
			
			
			case 3 -> {flag = false;
					   System.out.println("\t\t\tThankyou...:)");
			}//Exit
			
			default -> {
						System.out.println("\t\t\tInvalid choice....!");
		                System.out.println("\t\t\tTry again.....");
						}
			
			} //Setter
			
		}//while
		
		
	}
}


