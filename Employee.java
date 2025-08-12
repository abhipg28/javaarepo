package com.me.test;

public class Employee 
{
	private int id;
	
	public Employee(int id) {
		this.id = id;
	}
	
	public String toString() {
		return "" + id;
	}
	
	public void finalize() {
		System.out.println("finalize() is called");
	}
}
