package com.prajwal;
interface ATM1 {
	void withdraw();
	void show();
}
   class SBI  implements ATM1{
	   public void withdraw() {
		   System.out.println("money withdraw sucessfully");
	   }
	   public void show() {
		   System.out.println("Hello");
	   }
   }
   

public class InterfaceDemo {

	public static void main(String[] args) {
	SBI a = new SBI();
	a.withdraw();
	}

}
