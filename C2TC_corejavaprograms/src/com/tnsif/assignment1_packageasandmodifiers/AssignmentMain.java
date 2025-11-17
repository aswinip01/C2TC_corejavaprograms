package com.tnsif.assignment1_packageasandmodifiers;
import com.tnsif.assignment1_packageasandmodifiers.employee.*;
public class AssignmentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e;
e=new Manager("Aswini",10,70000,"HR");
if(e instanceof Manager) {
	System.out.println("ManagerDetails:"+e);
}
e=new Devolper("Aswini",11,60000,"Core java");
if(e instanceof Devolper) {
	System.out.println("Devolper Details"+e);
}
	}

}
