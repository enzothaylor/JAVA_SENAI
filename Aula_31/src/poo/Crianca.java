package poo;

public class Crianca {

	public static void main(String[] args) {

		Pessoa bebe = new Pessoa();
		
		bebe.nome = "Robson";
		bebe.idade = 2;
		bebe.genero = "Masculino";
		bebe.nacionalidade = "Brasileiro";
		bebe.etnia = "Preta";
		bebe.altura = 0.60;
		
		System.out.println("Nome: "+bebe.nome);
		
		Pessoa crianca = new Pessoa();
		crianca.nome = "Josefina";
		crianca.acordado = "Não";
		System.out.println("Nome: "+crianca.nome);
		crianca.falar();
		

	}

}
