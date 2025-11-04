package Laco_for;

public class Exemplo_10 {

	public static void main(String[] args) {

		int []numeros = {1,2,3,4,5,6,7,8,9};
		
		for (int i = 0; i < numeros.length; i++) {
			System.out.println("Numero: "+numeros[i]);
		}
		
		// quando quiser so exibir
		for (int i : numeros) {
			System.out.println("Numeros usando For each "+i);
		}

	}

}
