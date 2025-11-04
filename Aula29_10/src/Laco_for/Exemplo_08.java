package Laco_for;

public class Exemplo_08 {

	public static void main(String[] args) throws InterruptedException{

		for (int i = 0; i < 50; i++) {
			
			if (i%2 == 0) {
				System.out.println("O numero "+i+" é par");
			}
			
			Thread.sleep(1500);
		}
		
			
	}

}
