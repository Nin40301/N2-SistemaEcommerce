package ucb.poo.view;

import java.util.List;
import java.util.Scanner;

import ucb.poo.model.Produto;
import ucb.poo.control.PersistenciaProduto;

/**
 *
 * @author miguel
 */
public class ClassePrincipalMain {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("---------------- Sistema de Ecommerce ----------------");
            System.out.println("1 - Listar produto");
            System.out.println("2 - Adicionar produto ao carrinho");
            System.out.println("3 - Ver carrinho");
            System.out.println("4 - Remover produto do carrinho");
            System.out.println("5 - Finalizar compra");
            System.out.println("0 - Sair");
            System.out.print("Escolha a opcao: ");
            
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    listarProdutos();
                }

                case 2 -> {

                }

                case 3 -> {

                }


                case 4 -> {

                }
                
                case 5 -> {

                }
                    
                case 0 -> {
                    System.out.println("Finalizando sistema...");
                    return;
                }

                default -> System.out.println("Opcao invalida!");
            }

        }
    }
    
    private static void listarProdutos(){
        System.out.println("==== PRODUTOS DISPONIVEIS ====");
        
        PersistenciaProduto persistencia = new PersistenciaProduto();
        
        List<Produto> produtos = persistencia.listarTodos();
        
        if(produtos.isEmpty()){
            System.out.println("Nenhum produto encontrado.");
            return;
        }
        
        System.out.println("|  ID  |  NOME  |  PRECO  |  ESTOQUE  |");
        System.out.println("---------------------------------------");
        
        for(Produto produto : produtos){
            System.out.printf("|  %d  |  %s  |  %.2f  |  %d  |\n",
                    produto.getId(),
                    produto.getNome(),
                    produto.getPreco(), 
                    produto.getQuantidadeEmEstoque());
        }
        System.out.println("---------------------------------------");
    }
    
}
