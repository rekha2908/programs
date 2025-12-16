package org.excerise;

public class Rekha {
	
	public void stdDetails() {
		System.out.println("    ----------------    ");
	}
	
	public Rekha() {  // default constructor or non parameterized constructor
		System.out.println("----Students Details----");
	}
	
	public Rekha(int age, String gender) {
		
		
		this();
		System.out.println("Age : "+ age +" " + "Gender : "+gender);
		
	}
	
	public Rekha(String name) {
		
		this(32,"F");
		System.out.println("Name : "+name);
	}
	
	public static void main(String[] args) {
		Rekha r = new Rekha("Rekha"); 
		r.stdDetails();
	}

}
