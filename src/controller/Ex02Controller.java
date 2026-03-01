package controller;

public class Ex02Controller {

	public Ex02Controller() {
		// TODO Auto-generated constructor stub
		super();
	}
	public int contaNumeros(int n1, int n2) {
		
		// a condição de parada determina que quando o primeiro número for 0, a função retorna 0
		if(n1 == 0) {
			return 0;
		}
		//se o resto do 1° número dividido por 10 == 2° número, então
		// é somado +1 a quantidade de repetições do n1 no n2 e o número/10 é passado para a função
		if(n1%10 == n2) {
			return 1 + contaNumeros((n1/10), n2);
		}
		//se não for igual, o número é novamente dividido por 10 e passado para a função 
		else {
			return contaNumeros((n1/10), n2);
		}
	}

}
