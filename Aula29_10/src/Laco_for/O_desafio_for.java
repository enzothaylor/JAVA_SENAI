package Laco_for;
import java.util.Scanner;

public class O_desafio_for {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		String [] nomes = new String[10];
		
		
		for (int i = 0; i < nomes.length; i++) {
			System.out.println("Digite um nome: ");
			nomes = ler.next();
			System.out.println("Posição: "+i+"Nome: "+nomes[i]);
		}
		
	}	

}

