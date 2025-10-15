
public class Main {

	public static void main(String[] args) {
		
		//Iniciando o programa para o usuário
		Extras.limparConsole();
		Extras.mensagemInicial();
		Scan.TEXT();
		Extras.mensagemMenu();
		
		//Instanciando as filas
		ListaCategorias ft = new ListaCategorias();
		ListaProdutos fp = new ListaProdutos();
		  
		//IDs serão gerados pelo programa
		int idTipo = 1 , idProduto = 1, select;
		boolean confirmar;
		
		//Looping do Programa
		do{
			confirmar = false;
			Extras.corTexto('y');
			System.out.print("\tInsira operação desejada:");
			select = Scan.INT();
			Extras.corTexto('w');
			
			//Escolha de opções
			switch (select){
		      
			    //cadastrar uma categoria
				case 1:
					System.out.println("\n\tVocê escolheu CADASTRAR UMA CATEGORIA");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) idTipo = ListaCategorias.cadastrar(ft, idTipo);
					break;
		        
		        //cadastrar um produto
				case 2:
					System.out.println("\n\tVocê escolheu CADASTRAR UM PRODUTO");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) idProduto = ListaProdutos.cadastrar(fp, ft, idProduto);
					break;
		        
		        //consultar um produto
				case 3:
					System.out.println("\n\tVocê escolheu CONSULTAR UM PRODUTO");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) ListaProdutos.consultar (fp, ft);
					break;
		        
		        //consultar lista produtos
				case 4:
					System.out.println("\n\tVocê escolheu CONSULTAR LISTA DE PRODUTOS");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) ListaProdutos.consultarLista(fp, ft);
					break;
		        
				//consultar lista tipos
				case 5:
					System.out.println("\n\tVocê escolheu CONSULTAR LISTA DE CATEGORIAS");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) ListaCategorias.consultarLista(fp, ft);
					break;
					
				//remover um produto
				case 6:
					System.out.println("\n\tVocê escolheu REMOVER UM PRODUTO");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) ListaProdutos.remover(fp);
					break;
				
				//remover um tipo (fp, ft);
				case 7:
					System.out.println("\n\tVocê escolheu REMOVER UMA CATEGORIA");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) ListaCategorias.remover(ft, fp);
					//FILA TIPOS VEM COMO PRIMEIRO PARÂMETRO
					break;
					
				case 8:
				case 9:
					Extras.corTexto('m');
					System.out.println("\n\tProcurando alguma coisa especial?\n\tFunções 8 e 9 não existem!\n");
					Extras.divisoria();
					break;
					
				//salvar textos
				case 10:
					System.out.println("\n\tVocê escolheu SALVAR DADOS REGISTRADOS");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) Saves.salvarDados(ft, fp);
					break;
					
				//recuperar textos
				case 11:
					System.out.println("\n\tVocê escolheu CARREGAR DADOS SALVOS");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) Saves.carregarDados(ft, fp);
					break;
					
				//deletar todos os dados
				case 12:
					Extras.corTexto('r');
					System.out.println("\n\tVocê escolheu DELETAR TODOS OS REGISTROS");
					confirmar = Extras.confirmarOP();
					if (confirmar != false) Saves.deletarDados(ft, fp);
					break;
					
		        //Mensagem de finalização
				case 0:
					Extras.corTexto('r');
					System.out.println("\n\tFinalizando programa...\n\n");
		        	Extras.divisoria();
		        	Extras.corTexto('w');
		        	break;
		        
				default:
					Extras.corTexto('r');
					System.out.print(" \n\tOpção inválida! Tente novamente...\n\n");
					Extras.divisoria();
		    }
			
		  } while (select != 0);
	
	//Encerrando o programa
	Scan.FECHAR();
	return;
	}
}
