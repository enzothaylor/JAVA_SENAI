package Heranca_02;

public class Calculo_basico extends Calculo{

	
	public void somar(double a, double b) {
		this.setNumero_01(a);
		this.setNumero_02(b);
		double total = this.getNumero_01()+this.getNumero_02();
		System.out.println("Total: "+total);
	}

}
