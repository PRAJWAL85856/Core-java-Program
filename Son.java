package com.prajwal;
class grandfather{
	public void plot() {
		System.out.println("5CR");
	}
}
class father extends grandfather{
	public void car() {
		System.out.println("Kia");
	}
}
public class Son extends father {

	public static void main(String[] args) {
		Son Prajwal = new Son();
		Prajwal.plot();
		Prajwal.car();

	}

}
