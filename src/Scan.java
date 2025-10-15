import java.util.InputMismatchException;
import java.util.Scanner;

public class Scan {

	private static final Scanner scanner = new Scanner(System.in);
	private static boolean menuApareceu = false;
	
	static String TEXT() {
		//Essas condições servem somentos"\t>  " não aparecer na primeira vez que uso esse método
		if (menuApareceu == true) {
			Extras.corTexto('y');
			System.out.print("\t> ");
		}
		else {
			menuApareceu = true;
		}
		
		//Scanner para strings não precisam de tratamento de excessão
		return scanner.nextLine();
	}

	static int INT() {
		
		int valor = 0;
		boolean valido = false;
		
		while(valido != true) {
			
			Extras.corTexto('y');
			System.out.print("\t> ");
			
			try {
				valor = scanner.nextInt();
				valido = true;
			}
			catch (InputMismatchException IME){
				Extras.corTexto('r');
				System.out.println("\n\tEntrada inválida!\n\tInsira um número inteiro");
			}
			finally {
				
				scanner.nextLine(); // limpa o buffer retardado
			}	
		}
		
		return valor;
	}
		
	static float FLOAT() {
		
		float valor = 0;
		boolean valido = false;
		
		while(valido != true) {
			
			Extras.corTexto('y');
			System.out.print("\t> ");
			
			try {
				valor = scanner.nextFloat();
				valido = true;
			}
			catch (InputMismatchException IME){
				Extras.corTexto('r');
				System.out.println("\n\tEntrada inválida!\n\tInsira um número inteiro ou fracionário");
			}
			finally {
				
				scanner.nextLine(); // limpa o buffer retardado
			}	
		}
		
		return valor;
	}
	
	static void FECHAR() {
		scanner.close();
		return;
	}
}
