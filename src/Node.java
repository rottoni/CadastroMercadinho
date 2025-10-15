
public class Node {

//AQUI ESTÃO AS CLASSES DOS NÓS
	
//Classe dos nós dos tipos de produtos
	static class Categorias{
		
		int idTipo;			// Essa será a chave primária dos NodeTipos
		String nome;
		String metodoVenda; // Unidade ou por quilo
		float imposto;		// Percentual de imposto atribuído
		Categorias prox;
		  
	//Construtor
		public Categorias(int idTipo, String nome, String metodoVenda, float imposto, Categorias prox) {
			this.idTipo = idTipo;
			this.nome = nome;
			this.metodoVenda = metodoVenda;
			this.imposto = imposto;
			this.prox = prox;
		}
	}
	
//Classe dos nós cadastrados
	static class Produtos{
		
		int idProduto;			// Essa será a chave primária dos NodeProdutos
		String nome;
		float precoOriginal;	// Preco sem imposto aplicado, em reais
		int categoriaDoProduto; 		// Essa será a chave estrangeira (associa produtos a um único tipo)
		Produtos prox;
		  
		//Construtor
		public Produtos(int idProduto,  String nome, float precoOriginal, int categoriaDoProduto, Produtos prox) {
			this.idProduto = idProduto;
			this.nome = nome;
			this.precoOriginal = precoOriginal;
			this.categoriaDoProduto = categoriaDoProduto;
			this.prox = prox;
		}
	}
}