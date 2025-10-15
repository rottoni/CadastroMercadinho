import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Saves {

	static void salvarDados(ListaCategorias ft, ListaProdutos fp) {
	    try {
	    	
	        //TIPINSKI
	        FileWriter tiposWriter = new FileWriter("tipos.txt");

	        Node.Categorias ptrTipos = ft.inicio;
	        while (ptrTipos != null) {
	            tiposWriter.write(ptrTipos.idTipo + ";" + ptrTipos.nome + ";" + ptrTipos.metodoVenda +
	            		";" + ptrTipos.imposto + "\n");
	            ptrTipos = ptrTipos.prox;
	        }

	        tiposWriter.close();


	        // PRODUTINSKI
	        FileWriter produtosWriter = new FileWriter("produtos.txt");

	        Node.Produtos ptrProdutos = fp.inicio;
	        while (ptrProdutos != null) {
	            produtosWriter.write(ptrProdutos.idProduto + ";" + ptrProdutos.nome + ";" +
	                    ptrProdutos.precoOriginal + ";" + ptrProdutos.categoriaDoProduto + "\n");
	            ptrProdutos = ptrProdutos.prox;
	        }

	        produtosWriter.close();

	        Extras.corTexto('g');
	        System.out.println("\n\tDados salvos com sucesso!\n");
	        Extras.divisoria();

	    } catch (IOException e) {
	    	Extras.corTexto('r');
	        System.out.println("\n\tErro ao salvar dados! Tente novamente...");
	        Extras.divisoria();
	    }
	}
	
	static void carregarDados(ListaCategorias ft, ListaProdutos fp) {
	    try {
	    	
	        //TIPINEOS
	        BufferedReader tiposReader = new BufferedReader(new FileReader("tipos.txt"));
	        String linha;

	        while ((linha = tiposReader.readLine()) != null) {
	            String[] partes = linha.split(";");
	            int id = Integer.parseInt(partes[0]);
	            String nome = partes[1];
	            String metodoVenda = partes[2];
	            float imposto = Float.parseFloat(partes[3]);

	            // Inserir na fila de tipos
	            Node.Categorias novoTipo = new Node.Categorias(id, nome, metodoVenda, imposto, null);

	            if (ft.inicio == null) {
	                ft.inicio = novoTipo;
	            } else {
	            	Node.Categorias ptr = ft.inicio;
	                while (ptr.prox != null) ptr = ptr.prox;
	                ptr.prox = novoTipo;
	            }
	        }

	        tiposReader.close();


	        // PRODUTINEOS
	        BufferedReader produtosReader = new BufferedReader(new FileReader("produtos.txt"));

	        while ((linha = produtosReader.readLine()) != null) {
	            String[] partes = linha.split(";");
	            int id = Integer.parseInt(partes[0]);
	            String nome = partes[1];
	            float preco = Float.parseFloat(partes[2]);
	            int idTipo = Integer.parseInt(partes[3]);

	            // Inserir na fila de produtos
	            Node.Produtos novoProduto = new Node.Produtos(id, nome, preco, idTipo, null);

	            if (fp.inicio == null) {
	                fp.inicio = novoProduto;
	            } else {
	                Node.Produtos ptr = fp.inicio;
	                while (ptr.prox != null) ptr = ptr.prox;
	                ptr.prox = novoProduto;
	            }
	        }

	        produtosReader.close();

	        Extras.corTexto('g');
	        System.out.println("\n\tDados carregados com sucesso!\n");
	        Extras.divisoria();

	    } catch (IOException e) {
	    	Extras.corTexto('r');
	        System.out.println("\n\tErro ao carregar dados! Tente novamente...");
	        Extras.divisoria();
	    } catch (NumberFormatException e) {
	    	Extras.corTexto('r');
	        System.out.println("\n\tErro de formatação nos arquivos de dados. MEDO...");
	        Extras.divisoria();
	    }
	}
	
	static void deletarDados(ListaCategorias ft, ListaProdutos fp) {
		
		// CASO FILA DE TIPOS ESTEJA VAZIA
		if (ft.inicio == null) {
			Extras.corTexto('r');
			System.out.println("\tTodas as filas estão vazias...\n\tNão há tipos nem produtos registrados!\n\n");
			Extras.divisoria();
			return;
		}
		
		Node.Categorias ptrTipos = ft.inicio;
		Node.Categorias ptrTiposAnt = null;
		
		
		int contTipos = 0, contProdutos = 0;

		// PERCORRE A FILA DE TIPOS PARA REMOVER TODOS OS TIPOS
		while (ptrTipos != null) {
			
			//Atualiza lista de tipos
			Node.Categorias ptrTiposProx = ptrTipos.prox;

		    // PERCORRE A FILA DE PRODUTOS PARA REMOVER PRODUTOS DE CADA TIPO
		    Node.Produtos ptrProdutos = fp.inicio;
		    Node.Produtos ptrProdutosAnt = null;
		      
		    while (ptrProdutos != null) {

		    	// Atualiza a lista de produtos
		    	Node.Produtos ptrProdutosProx = ptrProdutos.prox;
		    		  
		    	if (ptrProdutosAnt == null) {
		    		fp.inicio = ptrProdutosProx;
		    	}
		    	else {
		    		ptrProdutosAnt.prox = ptrProdutosProx;
		    	}
		          
		    	contProdutos++;
		    	ptrProdutos = ptrProdutosProx; 
		    	continue;  // Para não atualizar ptrProdutosAnt erroneamente
		          
		    }

		     if (ptrTiposAnt == null) {
		    	 ft.inicio = ptrTipos.prox;
			 }
			 else {
			     ptrTiposAnt.prox = ptrTipos.prox;
			 }
		     
		     contTipos++;
		     ptrTipos = ptrTiposProx; 
		     continue;
		        
		   }

		Extras.corTexto('r');
		System.out.print("\n\tTodos os dados registrados foram deletados!");
		System.out.print("\n\tFormam deletados " + contProdutos + " produtos.");
		System.out.print("\n\tE foram deletados " + contTipos + " categorias de produtos\n\n");
		Extras.divisoria();
		
	}
	
	
}