package Laco_for;

public class Exemplo_07 {

	public static void main(String[] args) throws InterruptedException{
		int total = 0;
		
		for (int i = 1; i <= 10; i++) {
			for (int j = 0; j <= 10; j++) {
				total = i*j;
				
			System.out.println(i+"X"+j+":"+total);
			Thread.sleep(1500);
			}
			
			System.out.println("======================");
			System.out.println("Tabuada do "+i);
			System.out.println("======================");
		}
	}

}
