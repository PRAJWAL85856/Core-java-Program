package com.prajwal;
//single inheritance
class Dad{
	public void House () {
		System.out.println("1cr");
	}
	 public void car() {
		 System.out.println("BMW");
	 }
}

public class Child extends Dad {

	public static void main(String[] args) {
		Child Akshay = new Child ();
		Akshay.House();
		Akshay.car();
		

	}

}
