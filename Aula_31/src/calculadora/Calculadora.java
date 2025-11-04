package calculadora;
import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {
		
		String operacao;
		
		// INSTANCIANDO OS OBJETOS
		
		Calculo calc = new Calculo();
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite o numero: ");
		calc.numero_01 = ler.nextDouble();
		
		System.out.println("Digite o numero: ");
		calc.numero_02 = ler.nextDouble();
		
		System.out.println("Escolha a operação: 1- soma(+) 2- subtração(-) 3- divisão(/) 4- multiplicação(*)");
		operacao = ler.next();
		
		switch(operacao) {
			case "1":
				calc.somar(calc.numero_01,calc.numero_02);
			
				break;
		
			case "2":
				calc.subtracao(calc.numero_01,calc.numero_02);
				
				break;
				
			case "3":
				calc.divisao(calc.numero_01,calc.numero_02);
				
				break;
				
			case "4":
				calc.multiplicacao(calc.numero_01,calc.numero_02);
			
		default:
			System.out.println("Operação Inválida");
		}
		
		
	}

}
