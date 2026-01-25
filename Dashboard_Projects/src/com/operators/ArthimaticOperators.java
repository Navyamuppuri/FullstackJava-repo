package com.operators;

public class ArthimaticOperators {
	int x=5;
	int y=3;
	public void methodCalculate() {
		System.out.println(x+y);
		System.out.println(x-y);
		System.out.println(x*y);
		System.out.println(x%y);
		System.out.println(x/y);
		System.out.println("*********************");
		++x;
		y++;
		System.out.println(x+y);
		System.out.println(x-y);
		System.out.println(x*y);
		System.out.println(x%y);
		System.out.println(x/y);
	}

	public static void main(String[] args) {
		 ArthimaticOperators obj=new  ArthimaticOperators();
		obj.methodCalculate();

	}

}
