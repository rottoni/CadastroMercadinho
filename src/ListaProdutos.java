
//Fila para armazenar os produtos cadastrados
public class ListaProdutos {
		
	
	//Definidos os nós que serão o inicial e final da lista
	
	public Node.Produtos inicio, fim;
		
		static int cadastrar(ListaProdutos fp, ListaCategorias ft, int idProduto) {
		
			
			Node.Produtos novoNode = new Node.Produtos(0, "", 0.0f, 0, null);
						
			//Caso o nó seja o primeiro da fila
			if (fp.inicio == null) {
				fp.inicio = novoNode;
				fp.fim = novoNode;
			}
			
			//Senão for o primeiro
			else {
				fp.fim.prox= novoNode;
				fp.fim = novoNode;
			} 
			
			
			//Confirmando o categoria do novo produto a ser cadastrado
			Extras.corTexto('c');
		    System.out.println("\tInsira o ID da categoria desse novo produto:");
		    int confirmarID = Scan.INT();
		    String nomeDoTipo = null;
		    String metodoVendaProd = null;
		    
		    	//Verifica se o categoria informado existe na fila de tipos
		    	boolean IdTipoExiste = false;
		    	Node.Categorias ponteirotipos = ft.inicio;
		    	
		    	while (ponteirotipos != null) {
		    		
		    		//Se existir, o IdTipo, nome do categoria e método de venda serão atribuído no novo nó
		    		if (ponteirotipos.idTipo == confirmarID) {
		    			novoNode.categoriaDoProduto = confirmarID;
		    			nomeDoTipo = ponteirotipos.nome;
		    			metodoVendaProd = ponteirotipos.metodoVenda;
		    			IdTipoExiste = true;
		    			break;
		    		}
		    		ponteirotipos = ponteirotipos.prox;
		    	}
		    	
		    
		    	//Caso o categoria informado não exista, gera uma mensagem de erro e aborta o cadastro do produto
		    	if (IdTipoExiste != true) {
		    		Extras.corTexto('r');
		    		System.out.println("\n\tErro! Categoria informada não existe! Reinicie operação...\n");
		    		Extras.divisoria();
		    		return idProduto;
		    	}

		    //SE VALIDADO, CONTINUA O PROCESSO DE CADASTRO
		    	else {
		    		
		    		//Caso o nó seja o primeiro da fila
		    		if (fp.inicio == null) {
		    			fp.inicio = novoNode;
		    			fp.fim = novoNode;
		    		}
				
				//Senão for o primeiro
		    		else {
		    			fp.fim.prox = novoNode;
		    			fp.fim = novoNode;
		    		} 
		    	
				//Nome do Produto
				Extras.corTexto('c');
		    	System.out.println("\n\tInsira nome do novo produto: ");
		    	novoNode.nome = Scan.TEXT();
		    
		    	//Preço do produto
		    	Extras.corTexto('c');
		    	System.out.println("\n\tInsira preço original (sem imposto) do novo\n\tproduto em R$: ");
		    	novoNode.precoOriginal = Scan.FLOAT();

		    	//ID do produto e confirmação de inextencia do próximo elementor
		    	novoNode.idProduto = idProduto;
		    	novoNode.prox = null;
		    	

		    	//Confirmação do cadastro
		    	Extras.corTexto('g');
		    	System.out.println("\n\tProduto cadastrado com sucesso!");
		    	System.out.println("\tID do novo produto: " + novoNode.idProduto);
		    	System.out.println("\tCategoria desse produto: " + nomeDoTipo);
		    	System.out.println("\tMétodo de venda: " + metodoVendaProd + "\n\n");
		    	Extras.divisoria();
		    	
		    	//Finalizando função e mudando idProduto para o próximo produto
				return idProduto + 1;
		}
	}
		    	
		    	
	static void consultar (ListaProdutos fp, ListaCategorias ft) {

		
		//CASO FILA ESTEJA VAZIA
	    if (fp.inicio == null) {
	        Extras.corTexto('r');
	        System.out.println("\tFila está vazia, não há produtos a mostrar!\n\n");
	        Extras.divisoria();
	        return;
	    }
	    
	    //CONSULTAR A FILA
	    
	    Extras.corTexto('c');
	    System.out.println("\tInsira o ID do produto que deseja consultar:\n ");
	    int idConsultado = Scan.INT();
	    	
	    //Confirma se existe o ID informado
	    boolean existeID = false;
	    Node.Produtos ponteiro = fp.inicio;
	    	
	    while (ponteiro != null) {
	    	if (ponteiro.idProduto == idConsultado) {

	    		existeID = true;
	    		Extras.corTexto('w');
	    		System.out.println("\n\tInformações do produto consultado");
	    		Extras.corTexto('b');
	    		System.out.print("\n\tID do produto: " + ponteiro.idProduto);
	    		Extras.corTexto('c');
	    		System.out.print("\n\tNome do produto: " + ponteiro.nome);
	    		System.out.printf("\n\tPreço sem imposto: R$ %.2f", ponteiro.precoOriginal);
	    		System.out.printf("\n\tPreço com imposto: R$ %.2f", tributar(ponteiro, ft));
	    		System.out.print("\n\tID da categoria desse produto: " + ponteiro.categoriaDoProduto);
	    		
	    		
	    		//PARA PEGAR O MÉTODO DE VENDA:
	    		Node.Categorias ptrtipo = ft.inicio;
	    		String metodoVendaProd = null;
	    		while(ptrtipo != null) {
	    			if (ptrtipo.idTipo == ponteiro.categoriaDoProduto) {
	    				metodoVendaProd = ptrtipo.metodoVenda;
	    				break;
	    			}
	    			ptrtipo = ptrtipo.prox;	
	    		}
	    		
	    		System.out.print("\n\tMétodo de venda: " + metodoVendaProd);
	    		System.out.println("\n");
	    		Extras.divisoria();
	    		break;
	    	}
	    		ponteiro = ponteiro.prox;
	    }
	    
	    if (existeID != true) {
	    	Extras.corTexto('r');
	    	System.out.println("\tProduto não encontrado!\n\tID não está cadastrado\n\n");
	    	Extras.divisoria();
	    }
	    
	    return;   
	}
	
	//MÉTODO PARA CONSULTAR LISTA DOS PRODUTOS
	static void consultarLista (ListaProdutos fp, ListaCategorias ft) {
		
		//CASO FILA ESTEJA VAZIA
	    if (fp.inicio == null) {
	        Extras.corTexto('r');
	        System.out.println("\n\tFila está vazia, não há produtos a mostrar!\n\n");
	        Extras.divisoria();
	        return;
	    }
	    
	    //CONSULTAR A FILA
	
	    Extras.corTexto('w');
	    System.out.println("\n\tLista de produtos registrados\n");
	    Extras.corTexto('b');
	    Node.Produtos ponteiro = fp.inicio;
	    	
	    while (ponteiro != null) {
	    	
	    	Extras.corTexto('b');
    		System.out.println("\n\tID do produto: " + ponteiro.idProduto);
    		Extras.corTexto('c');
    		System.out.print("\n\tNome do produto: " + ponteiro.nome);
    		System.out.printf("\n\tPreço sem imposto: R$ %.2f", ponteiro.precoOriginal);
    		System.out.printf("\n\tPreço com imposto: R$ %.2f", tributar(ponteiro, ft));
    		System.out.println("\n\tID da categoria desse produto: " + ponteiro.categoriaDoProduto);
    		
    		//PARA PEGAR O MÉTODO DE VENDA:
    		Node.Categorias ptrtipo = ft.inicio;
    		String metodoVendaProd = null;
    		while(ptrtipo != null) {
    			if (ptrtipo.idTipo == ponteiro.categoriaDoProduto) {
    				metodoVendaProd = ptrtipo.metodoVenda;
    				break;
    			}
    			ptrtipo = ptrtipo.prox;	
    		}
    		
    		System.out.print("\n\tMétodo de venda: " + metodoVendaProd);
    		System.out.println("\n");
	    	
	    	ponteiro = ponteiro.prox;
	    }
	    
	    Extras.divisoria();
	    return;
	}
	
	//Método para remover um único produto XD
	
	static void remover(ListaProdutos fp) {
		
		// CASO FILA DE PRODUTOS ESTEJA VAZIA
		if (fp.inicio == null) {
			Extras.corTexto('r');
			System.out.println("\tFila está vazia, não há categorias registradas!\n\n");
			Extras.divisoria();
			return;
		}

		Extras.corTexto('c');
		System.out.println("\tInsira o ID do produto que será removido:");
		
		int idRemover = Scan.INT();
		Extras.corTexto('w');
		
		
		Node.Produtos ptr = fp.inicio;
		Node.Produtos ptrAnt = null;
		boolean existeID = false;
		      
		while (ptr != null) {

			if (ptr.idProduto == idRemover) {

				existeID = true;
		
		    	
		    	Extras.corTexto('r');
		    	System.out.println("\tRemovendo o produto com ID " + ptr.idProduto + "...");
		    	System.out.println("\tProduto " + ptr.nome + " removido com sucesso!\n\n");
		    	
		    	// Atualiza a lista
		    	Node.Produtos ptrProximo = ptr.prox;
		    		  
		    	//se primeiro nó
			   	if (ptrAnt == null) {
				    fp.inicio = ptr.prox;

				    //se único nó
				    if (fp.fim == ptr) {
				        fp.fim = null;
				    }
				}
			   
			   //qualquer outro nó
			   else {
				    ptrAnt.prox = ptr.prox;

				    // se último nó
				    if (fp.fim == ptr) {
				        fp.fim = ptrAnt;
				    }
			   }
		          
		        ptr = ptrProximo; 
		        break;  // Para não atualizar ptrProdutosAnt erroneamente
		   }

		   ptrAnt = ptr;
		   ptr = ptr.prox;
		}

		      
		   // Mensagem caso nenhum produto tenha sido encontrado
		   if (existeID != true) {
		        Extras.corTexto('r');
		        System.out.println("\n\tNenhum produto do com o ID " + idRemover + " foi encontrado!\n\n"); 
		   }

		   else {
			   
		   }
		   
		   Extras.divisoria();
		   return;
	}

	
	//Método para tributar, sem deixar nos métodos de consulta
	static float tributar (Node.Produtos produto, ListaCategorias ft){
		
		Node.Categorias ponteirinho = ft.inicio;
		float imposto = 0.0f;
		
		while (ponteirinho != null) {
	    	if (ponteirinho.idTipo == produto.categoriaDoProduto) {
	    		imposto = ponteirinho.imposto;
	    		break;
	    	}
	    	ponteirinho = ponteirinho.prox;
	    }
		
		float precoComImposto = (produto.precoOriginal * imposto / 100) + produto.precoOriginal;
		return precoComImposto;
	}
}
