package calculadora;

public class Calculo {

	double numero_01;
	double numero_02;
	double total;
	
	public void somar(double a, double b){
		numero_01 = a;
		numero_02 = b;
		
		total = numero_01+numero_02;
		System.out.println("Total: "+total);
	}
	
	public void subtracao(double a, double b) {
		numero_01 = a;
		numero_02 = b;
		
		total = numero_01-numero_02;
		System.out.println("Total: "+total);
	}
	
	public void divisao(double a, double b) {
		numero_01 = a;
		numero_02 = b;
		
		total = numero_01/numero_02;
		System.out.println("Total: "+total);
	}
	
	public void multiplicacao(double a, double b) {
		numero_01 = a;
		numero_02 = b;
		
		total = numero_01*numero_02;
		System.out.println("Total: "+total);
	}
}
