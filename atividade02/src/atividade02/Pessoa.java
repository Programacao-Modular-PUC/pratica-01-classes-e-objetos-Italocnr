package atividade02;

import java.lang.Math;

public class Pessoa {
	private String firstName;
	private String lastName;
	private int age;
	private double height;
	private double weight;
	private double IMC;
	
	public Pessoa(String firstName, String lastName, int age, double height, double weight){
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.height = height;
		this.weight = weight;
	}
	
	// setters
	public void setFirstName(String name) {this.firstName = name;}
	public void setLastName(String lastname) {this.lastName = lastname;}
	public void setAge(int age) {this.age = age;}
	public void setHeight(double height) {this.height = height;}
	public void setWeight(double weight) {this.weight = weight;}
	public void setIMC(double IMC) {this.IMC = IMC;}
	 
	// getters
	
	public String getFirstName() { return firstName;}
	public String getLastName() {return lastName;}
	public int getAge() {return age;}
	public double getHeight() {return height;}
	public double getWeight() {return weight;}
	public double getIMC() {return IMC;}
	
	public double calculateIMC() {
		setIMC(weight / Math.pow(height,2));
		return getIMC();
	}
	
	public String calculateBodyMassRange() {
		String bodyMassRange = "";
		double IMC = getIMC();
		
		if (IMC < 18.5) {
			bodyMassRange = "Abaixo do peso";
		}
		else if (IMC >= 18.5 && IMC <= 24.9 ) {
			bodyMassRange = "Peso normal";
		}
		else if (IMC >= 25 && IMC <= 29.9) {
			bodyMassRange = "Sobrepeso";
		}
		else if (IMC >= 30 && IMC <= 34.9) {
			bodyMassRange = "Obesidade grau 1";
		}
		else if (IMC >= 35 && IMC <= 39.9) {
			bodyMassRange = "Obesidade grau 2";
		}
		else {
			bodyMassRange = "Obesidade grau 3";
		}
		
		return bodyMassRange;
	}
}
