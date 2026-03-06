package atividade01;

import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Triangulo triangulo1 = new Triangulo();
		
		double c1,c2;
		
		System.out.println("Digite o valor de c1:");
		c1 = sc.nextDouble();
		System.out.println("Digite o valor de c2:");
		c2 = sc.nextDouble();
		
		triangulo1.setC1(c1);
		triangulo1.setC2(c2);
		
		triangulo1.calculaHipotenusa();
		triangulo1.calcularArea();
		
		System.out.println("O valor da hipotenusa e: " + triangulo1.getH());
		System.out.println("O valor da area e: " + triangulo1.getArea());
		
		sc.close();
	}
}
