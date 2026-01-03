package com.start;
import java.util.Scanner;
import com.controller.MyController;
import com.dto.EmployeeDTO;

public class Launch {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		System.out.println("***** WELCOME TO EMPLOYEE MANAGEMENT SYSTEM *****\n");
		MyController controller= new MyController();
		while(true) {
			System.out.println(" Press-1 : Add Employee");
			System.out.println(" Press-2 : Read All Employee");
			System.out.println(" Press-3 : Delete Signal Employee");
			System.out.println(" Press-4 : Update Signal Employee");
			System.out.println(" Press-5 : Exit\n");
			
			Scanner scanner = new Scanner(System.in);
			System.out.println("Enter  Your Choice :");
			int choice =scanner.nextInt();
			if(choice==5) {
				System.out.println(" THANKS FOR USING");
				break;
			}
			switch(choice) {
			case 1:
				System.out.println(" Add Employee\n");
				System.out.println("Enter EID");
				int eid=scanner.nextInt();
				System.out.println(" Enter EnrAge");
				int eage=scanner.nextInt();
				System.out.println("ENTER EPINCODE");
				int epincode =scanner.nextInt();
				
				EmployeeDTO edto=new EmployeeDTO(eid, eage, epincode);
				int res=controller.addEmployee(edto);
				if(res==100) {
					System.out.println(" DATA INSERTED SUCESSFULLY");
				}
				else {
					System.out.println(" SOMTHING WENT  WRONG");
				}
				break;
			case 2:
				System.out.println("Read All Employee\n");
				break;
			case 3:
				System.out.println("Delete Signal Employee\n");
				break;
			case 4:
				System.out.println(" Update Signal Employee\n");
				break;
				default :
					System.out.println(" Wrong choice \n");
					break;
			}
			
		}

	}

}
