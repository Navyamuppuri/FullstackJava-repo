package com.while_loop;

public class Neonnumber {
	 public static boolean isNeon(int num) {
	        int square = num * num;
	        int sum = 0;

	        while (square > 0) {
	            sum += square % 10;
	            square /= 10;
	        }
	        return sum == num;
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Neonnumber L3=new Neonnumber();
		System.out.println(L3.isNeon(9)?"NeonNumber":"Not NeonNumber");
	}
	

}
