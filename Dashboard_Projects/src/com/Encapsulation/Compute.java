package com.Encapsulation;

class Example{
	public void showBrand() {
		System.out.println("Brand: Dell");
	}
}
class Subclass extends Example{
	public void showModel() {
		System.out.println("Model: XPS 15");
	}
}
public class Compute {

	public static void main(String[] args) {
		Subclass SC=new Subclass();
	     SC.showBrand();
	     SC.showModel();
		
	}

}
