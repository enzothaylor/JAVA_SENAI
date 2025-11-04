package Calculadoraprof;

public class Calculo {

	private double num01;
	private double num02;
	private double total;
	
	public void setNum01(double a) {
		this.num01 = a;
	}
	
	public double getNum01() {
		return this.num01;
	}
	
	public void somar(double a, double b) {
		this.num01=a;
		this.num02=b;
		this.total= num01+num02;
	}

}
