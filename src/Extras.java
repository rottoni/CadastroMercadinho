import java.io.IOException;

public class Extras {

	//ESSA É A CLASSE PARA FUNCIONALIDADES GERAIS
	
	
	//Método para limpar o console no CMD
		public static void limparConsole() {
		    try {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} catch (InterruptedException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	
	//Método para mudar a cor do texto
	static void corTexto(char caracterParaCor){
		
		int r, g , b;
		
		switch (caracterParaCor){

		case 'w': r = 255; g = 255; b = 255; 	break; //branco
		case 'r': r = 255; g = 50;  b = 50; 	break; //vermelho
		case 'y': r = 255; g = 240; b = 150;  	break; //amarelo
		case 'g': r = 100; g = 255; b = 100;  	break; //verde
		case 'l': r = 160; g = 255; b = 160;	break; //lima
		case 'c': r = 100; g = 180; b = 255;  	break; //ciano
		case 'b': r = 80;  g = 120; b = 255;  	break; //azul
		case 'm': r = 200; g = 0;   b = 255;  	break; //magenta
		default:  r = 120; g = 120; b = 120;	//cor para erro
		    
		}
		 
		System.out.print("\033[38;2;" + r + ";" + g + ";" + b + "m");
	}

	
	
	
	//Método para criar divisórias
	static void divisoria(){
		corTexto('m');
		System.out.println
		(" #------------------------------------------------------#\n\n");
	}
	
	//Método para gerar a mensagem inicial ao usuário
	
	static void mensagemInicial(){
		
		System.out.println("\n");
		divisoria();
		System.out.print("       C A D A S T R O   D O   M E R C A D I N H O\n\n");
		corTexto('w'); 
		System.out.print("\tPrograma por: Rafael Ramos Ottoni de Castro\n");
		System.out.print("          Aperte 'ENTER' para iniciar o programa!\n\n\n");
		divisoria();
	
	}
	
	static void mensagemMenu() {
		  
		System.out.println("                M E N U   D E   O P Ç Õ E S\n");
		corTexto('w'); 
		System.out.println("               Digite o número correspondente \n\t\t   à operação desejada!\n\n\n");
		
		//Opção 1
			corTexto('b');
			System.out.print(" \t1.");
			corTexto('c');
			System.out.print(" Cadastrar categoria de produto\n\n");
		
		//Opção 2
			corTexto('b');
			System.out.print(" \t2.");
			corTexto('c');
			System.out.print(" Cadastrar produto\n\n");
		
		//Opção 3
			corTexto('b');
			System.out.print(" \t3.");
			corTexto('c');
			System.out.print(" Consultar dados de um produto\n\n");
		
		//Opção 4
			corTexto('b');
			System.out.print(" \t4.");
			corTexto('c');
			System.out.print(" Consultar lista dos produtos cadastrados\n\n");
		
		//Opção 5
			corTexto('b');
			System.out.print(" \t5.");
			corTexto('c');
			System.out.print(" Consultar lista das categorias cadastradas\n\n");
		
		//Opção 6
			corTexto('b');
			System.out.print(" \t6.");
			corTexto('c');
			System.out.print(" Remover um produto\n\n");
		
		//Opção 7
			corTexto('b');
			System.out.print(" \t7.");
			corTexto('c');
			System.out.print(" Excluir uma categoria de produto cadastrada\n\n");
			
		//Opção 10
			corTexto('g');
			System.out.print(" \t10.");
			corTexto('l');
			System.out.print(" Salvar dados registrados\n\n");
			
		//Opção 11
			corTexto('g');
			System.out.print(" \t11.");
			corTexto('l');
			System.out.print(" Carregar dados salvos\n\n");
			
		//Opção 12
			corTexto('g');
			System.out.print(" \t12.");
			corTexto('l');
			System.out.print(" Deletar todos os dados registrados\n\n");
			
		//Opção 0
			corTexto('r');
			System.out.print(" \t0. Fechar o programa\n\n\n");
			divisoria();

	}
	
	//MÉTODO PARA CONFIRMAR A OPERAÇÃO
	static boolean confirmarOP() {
		System.out.println("\tConfirmar operação?\n\tDigite apenas 'Y' ou 'y' para confirmar\n\tou qualquer outra coisa para cancelar");
		String confirmar = Scan.TEXT();
		
		if (confirmar.equalsIgnoreCase("y")) {
			System.out.print("\n\n");
			return true;
		}
		else {
			corTexto('r');
			System.out.println("\t\tCancelando operação...\n\n");
			Extras.divisoria();
			return false;
		}
		
	}
}
