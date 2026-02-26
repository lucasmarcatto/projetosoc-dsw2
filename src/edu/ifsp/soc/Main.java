package edu.ifsp.soc;

public class Main {
	public static void main(String[] args) {
		
		ClienteDAO clienteDao = new ClienteDAO();
		
		Cliente cliente = clienteDao.findById(1);
		
		System.out.println("Nome: " + cliente.getNome());
		System.out.println("E-mail: " + cliente.getEmail());
		
		System.out.println("===");
		ProdutoDAO produtoDao = new ProdutoDAO();
		
		Produto produto = produtoDao.findById(2);
		
		System.out.println("Descrição: " + produto.getDescricao());
		System.out.println("Preço: " + produto.getPreco());
	}
}
