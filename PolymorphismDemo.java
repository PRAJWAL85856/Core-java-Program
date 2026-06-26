package com.prajwal;
//Run-time polymorpism
//method overriding
 class Women{public void work() {
	 System.out.println("Women is working");
	 
 }
	 
 }
 class Teacher extends Women{
	 public void work() {
		 System.out.println("Teacher is teaching");
	 }
 }

public class PolymorphismDemo {

	public static void main(String[] args) {
		Women w = new Women();
		w.work();
	}

}
