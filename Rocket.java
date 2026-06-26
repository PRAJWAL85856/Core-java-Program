package com.prajwal;

class fuleloading extends Thread {
	public void run() {
		try {
			System.out.println("Fule loading stadard....");
			Thread.sleep(3000);
			System.out.println("Fuel loading completed");
		
		
	} catch (InterruptedException e) {
		System.out.println(e);
	} }}


class NavigationSystem extends Thread {
	public void run () {
		try {
			System.out.println("Starting navigation system......");
			Thread.sleep(4000);
			System.out.println("Navigation Ready");
		
		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}
}
public class Rocket {

	public static void main(String[] args) {
fuleloading t1 = new fuleloading();
NavigationSystem t3 = new NavigationSystem();
t1.start();
t3.start();
try {
	t1.join();
	t3.join();
} catch (InterruptedException e) {
	System.out.println(e);
}
	System.out.println("\n All System Ready!");
	System.out.println("Launching in....");
	try {
		Thread.sleep(1000);
		System.out.println("3");
		Thread.sleep(1000);
		System.out.println("2");
		Thread.sleep(1000);

		System.out.println("1");
		System.out.println("Rocket Launched Sucessfully");

   } catch (InterruptedException e) {
	   System.out.println(e);
   }
	
	}
	

}
