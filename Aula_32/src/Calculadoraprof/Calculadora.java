package Calculadoraprof;

import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {

		Calculo calc = new Calculo();
		
		calc.setNum01(5.6);
		System.out.println(calc.getNum01());
		
		//=========================================
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite um numero: ");
		calc.setNum01(ler.nextDouble());
		System.out.println(calc.getNum01());
		
		//========================================
		
		System.out.println("Digite um numero: ");
		double a = ler.nextDouble();
		calc.setNum01(a);
		System.out.println(calc.getNum01());

	}
}
