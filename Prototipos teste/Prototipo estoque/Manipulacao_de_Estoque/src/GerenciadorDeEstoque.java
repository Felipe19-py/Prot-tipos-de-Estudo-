import java.util.Scanner;

public class GerenciadorDeEstoque {
    private static final int MAX_PRODUTOS = 100;
    private Produto[] estoque;
    private int numProdutos;

    public GerenciadorDeEstoque() {
        estoque = new Produto[MAX_PRODUTOS];
        numProdutos = 0;
    }

    public void adicionarProduto(String nome, double preco, int quantidade) {
        if (numProdutos < MAX_PRODUTOS) {
            estoque[numProdutos] = new Produto(nome, preco, quantidade);
            numProdutos++;
            System.out.println("Produto adicionado com sucesso.");
        } else {
            System.out.println("Limite máximo de produtos atingido.");
        }
    }

    public void exibirEstoque() {
        if (numProdutos == 0) {
            System.out.println("Estoque vazio.");
        } else {
            System.out.println("Estoque:");
            for (int i = 0; i < numProdutos; i++) {
                System.out.println(estoque[i]);
            }
        }
    }

    public void atualizarQuantidade(String nomeProduto, int novaQuantidade) {
        for (int i = 0; i < numProdutos; i++) {
            if (estoque[i].getNome().equals(nomeProduto)) {
                estoque[i].setQuantidade(novaQuantidade);
                System.out.println("Quantidade atualizada com sucesso.");
                return;
            }
        }
        System.out.println("Produto não encontrado no estoque.");
    }

    public double calcularValorTotalEstoque() {
        double total = 0;
        for (int i = 0; i < numProdutos; i++) {
            total += estoque[i].calcularValorTotal();
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorDeEstoque gerenciador = new GerenciadorDeEstoque();

        while (true) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar Produto");
            System.out.println("2. Exibir Estoque");
            System.out.println("3. Atualizar Quantidade de Produto");
            System.out.println("4. Calcular Valor Total do Estoque");
            System.out.println("5. Sair");

            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do produto: ");
                    String nome = scanner.next();
                    System.out.print("Preço do produto: ");
                    double preco = scanner.nextDouble();
                    System.out.print("Quantidade do produto: ");
                    int quantidade = scanner.nextInt();
                    gerenciador.adicionarProduto(nome, preco, quantidade);
                    break;
                case 2:
                    gerenciador.exibirEstoque();
                    break;
                case 3:
                    System.out.print("Nome do produto: ");
                    String nomeProduto = scanner.next();
                    System.out.print("Nova quantidade: ");
                    int novaQuantidade = scanner.nextInt();
                    gerenciador.atualizarQuantidade(nomeProduto, novaQuantidade);
                    break;
                case 4:
                    System.out.println("Valor total do estoque: R$" + gerenciador.calcularValorTotalEstoque());
                    break;
                case 5:
                    System.out.println("Saindo...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}