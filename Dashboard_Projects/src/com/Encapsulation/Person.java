package com.Encapsulation;

class Person1{
	Person1(){
		System.out.println("Person object created");
	}
}
class Student extends Person1{

	public Student() {
		super();
		System.out.println("Student object created");
	}
}

public class Person {

	public static void main(String[] args) {
		Student S=new Student();

	}

}
