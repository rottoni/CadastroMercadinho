
//Fila para armazenar os categorias de produtos
public class ListaCategorias {

	//Definidos os nós que serão o inicial e final da lista
	public Node.Categorias inicio, fim;
		
		static int cadastrar(ListaCategorias ft, int idTipo){
			
			Node.Categorias novoNode = new Node.Categorias(0, "", "", 0.0f, null);
			
			//Caso o nó seja o primeiro da fila
			if (ft.inicio == null) {
				ft.inicio = novoNode;
				ft.fim = novoNode;
			}
			
			//Senão for o primeiro
			else {
				ft.fim.prox= novoNode;
				ft.fim = novoNode;
			}  
			
			//Inserindo os elementos do novo node
			
			//NOME
			Extras.corTexto('c');
			System.out.println("\tInsira o nome da sua nova categoria:");
			novoNode.nome = Scan.TEXT();
						
			//IMPOSTO
			Extras.corTexto('c');
			System.out.println("\n\tInsira percentual de imposto dessa categoria\n\t(Não inclua o símbolo de porcentagem):");
			novoNode.imposto = Scan.FLOAT();
			
			//MÉTODO DE VENDA
			Extras.corTexto('c');
			System.out.println("\tEssa categoria de produto será vendida\n\tpor unidade ou por quilo?" +
			"\n\tInsira 'u' para unidade ou 'q' para quilo:");
			
			String escolha;
			boolean escolhaValida = false;
			while( escolhaValida != true) {
				
				escolha = Scan.TEXT();
				
				if (escolha.equalsIgnoreCase("u")) {
					novoNode.metodoVenda = "Por unidade";
					escolhaValida = true;
				}
				else if (escolha.equalsIgnoreCase("q")) {
					novoNode.metodoVenda = "Por quilo";
					escolhaValida = true;
				}
				else {
					Extras.corTexto('r');
					System.out.println("\n\tInsira uma letra válida! Tente novamente...");
				}
			}
			
					
			//Gerando novo ID e confirmando inexistencia do próximo elemento
			novoNode.idTipo = idTipo;
			novoNode.prox = null;
			
			//Confirmação de cadastro de categoria
			Extras.corTexto('g');
			System.out.println("\n\tCategoria de produto cadastrada com sucesso!");
			System.out.println("\tID da nova categoria: " + novoNode.idTipo + "\n\n");
			Extras.divisoria();
			Extras.corTexto('w');
			
			//Finalizando o método e retornando novo categoria pro próximo categoria
			return idTipo + 1;
		}
		
		static void consultarLista (ListaProdutos fp, ListaCategorias ft) {
			
			//CASO FILA ESTEJA VAZIA
		    if (ft.inicio == null) {
		        Extras.corTexto('r');
		        System.out.println("\n\tFila está vazia, não há categorias a mostrar!\n\n");
		        Extras.divisoria();
		        return;
		    }
		    
		    //CONSULTAR A FILA
		
		    Extras.corTexto('w');
		    System.out.println("\n\tLista de categorias de produtos\n");
		    Extras.corTexto('b');
		    Node.Categorias ponteiro = ft.inicio;
		    	
		    while (ponteiro != null) {
		    	
		    	Extras.corTexto('b');
	    		System.out.println("\n\tID da categoria de produto: " + ponteiro.idTipo);
	    		Extras.corTexto('c');
	    		System.out.print("\n\tNome da categoria: " + ponteiro.nome);
	    		System.out.print("\n\tNome da categoria: " + ponteiro.metodoVenda);
	    		System.out.print("\n\tImposto para os produtos: " + ponteiro.imposto + " %");
	    		
	    		Node.Produtos ponteiroz = fp.inicio;
	    		int contProdutos = 0;
	    		
	    		while (ponteiroz != null) {
		    		
		    		if (ponteiroz.categoriaDoProduto == ponteiro.idTipo) {
		    			contProdutos ++;
		    			
		    		}
		    		ponteiroz = ponteiroz.prox;
		    	}
	    		
	    		System.out.print("\n\tQuantidade de produtos dessa categoria: " + contProdutos);
	    		System.out.println("\n");
	    		
		    	ponteiro = ponteiro.prox;
		    }
		    
		    Extras.divisoria();
		    return;
		}
		
		
		//Método para remover categorias e produtos associados
		static void remover(ListaCategorias ft, ListaProdutos fp) {

			// CASO FILA DE CATEGORIAS ESTEJA VAZIA
			if (ft.inicio == null) {
			  Extras.corTexto('r');
			  System.out.println("\tFila está vazia, não há categorias registradas!\n\n");
			  Extras.divisoria();
			  return;
			}

			//CONTINUANDO PROCEDIMENTO
			
			Extras.corTexto('c');
			System.out.println("\tInsira ID da categoria que será removida:\n ");
			
			int idSeraRemovido = Scan.INT();
			Extras.corTexto('w');

			//Ponteiro para um nó e outro pro nó anterior
			Node.Categorias ptrTipos = ft.inicio;
			Node.Categorias ptrTiposAnt = null;

			//Confirmação se id existe, se há produtos associados ao id e quantos estão associados
			boolean idExiste = false;
			boolean existeProdutos = false;
			int contProdutos = 0;

			// PERCORRE A FILA DE CATEGORIAS PARA ENCONTRAR O CATEGORIA A SER REMOVIDO
			while (ptrTipos!= null) {

			    if (ptrTipos.idTipo == idSeraRemovido) {
			      idExiste = true;

			      // PERCORRE A FILA DE PRODUTOS PARA REMOVER PRODUTOS DO CATEGORIA
			      Node.Produtos ptrProdutos = fp.inicio;
			      Node.Produtos ptrProdutosAnt = null;
			      
			      while (ptrProdutos != null) {

			    	  if (ptrProdutos.categoriaDoProduto == idSeraRemovido) {

			    		  existeProdutos = true;
			    		  contProdutos++;
			    		  
			    		  Extras.corTexto('r');
			    		  System.out.printf("\n\tRemovendo o %dº produto da categoria %d", contProdutos, idSeraRemovido);
			    		  System.out.println("\n\tID: " + ptrProdutos.idProduto);

			    		  // Atualiza a lista
			    		  Node.Produtos ptrProdutosProx = ptrProdutos.prox;
			    		  
			    		  	//se primeiro nó
						   	if (ptrProdutosAnt == null) {
							    fp.inicio = ptrProdutos.prox;

							    //se único nó
							    if (fp.fim == ptrProdutos) {
							        fp.fim = null;
							    }
							}
						   
						   //qualquer outro nó
						   else {
							    ptrProdutosAnt.prox = ptrProdutos.prox;

							    // se último nó
							    if (fp.fim == ptrProdutos) {
							        fp.fim = ptrProdutosAnt;
							    }
						   }
			          
			          ptrProdutos = ptrProdutosProx; 
			          continue;  // Para não atualizar ptrProdutosAnt erroneamente
			        }

			    	
			        ptrProdutosAnt = ptrProdutos;
			        ptrProdutos = ptrProdutos.prox;
			   }

			      
			   // Mensagem caso nenhum produto do categoria tenha sido encontrado
			   if (existeProdutos != true) {
			        Extras.corTexto('b');
			        System.out.printf("\n\tNenhum produto do categoria com ID %d foi encontrado!", idSeraRemovido);
			        Extras.divisoria();
			        return;
			   }

			   // REMOÇÃO DO CATEGORIA
			   
			   //se primeiro nó
			   if (ptrTiposAnt == null) {
				    ft.inicio = ptrTipos.prox;

				    //se único nó
				    if (ft.fim == ptrTipos) {
				        ft.fim = null;
				    }
				}
			   
			   //qualquer outro nó
			   else {
				    ptrTiposAnt.prox = ptrTipos.prox;

				    // se último nó
				    if (ft.fim == ptrTipos) {
				        ft.fim = ptrTiposAnt;
				    }
				}


			   Extras.corTexto('g');
			   System.out.println("\n\tCategoria removida com sucesso!\n\n");
			   Extras.divisoria();
			   Extras.corTexto('w');
			   return;
		}

	    ptrTiposAnt = ptrTipos;
		ptrTipos = ptrTipos.prox;
	}

    // SE O CATEGORIA NÃO EXISTE
		if (idExiste != true) {
			Extras.corTexto('r');
			System.out.println("\n\tCategoria informada não existe!\n\tTente reiniciar operação...\n");
			Extras.divisoria();
			return;
		}
	}
			
}