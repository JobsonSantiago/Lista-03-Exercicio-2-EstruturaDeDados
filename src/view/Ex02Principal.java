package view;
import controller.Ex02Controller;
import javax.swing.JOptionPane;

public class Ex02Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1 = 0;
		int n2 = -1;
		
		while(n1<10 || n1>999999) {
			n1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o número: "));
		}
		while(n2<0 || n2>9) {
			n2 = Integer.parseInt(JOptionPane.showInputDialog(null, "DIgite o 2° número"));
		}
		Ex02Controller ex = new Ex02Controller();
		
		System.out.println("O número '"+n2+ "' aparece "+ex.contaNumeros(n1,n2)+" vez(es) "
				+ "no número '"+n1+"'");
				
	}

}
