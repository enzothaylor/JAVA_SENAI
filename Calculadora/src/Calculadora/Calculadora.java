package Calculadora;
import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {
		Calculo_basico calc = new Calculo_basico();
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite um numero: ");
		calc.numero_01 = ler.nextDouble();
		
		System.out.println("Digite um numero: ");
		calc.numero_02 = ler.nextDouble();
		
		calc.somar(calc.numero_01, calc.numero_02);

	}

}
