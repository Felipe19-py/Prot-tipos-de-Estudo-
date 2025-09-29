public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(5); // Criando uma biblioteca com capacidade para 5 livros


        biblioteca.adicionarLivro(0, new Livro("A Culpa é das Estrelas", "John Green"));
        biblioteca.adicionarLivro(1, new Livro("O Senhor dos Anéis", "J.R.R. Tolkien"));
        biblioteca.adicionarLivro(2, new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling"));


        biblioteca.exibirLivrosDisponiveis();


        biblioteca.emprestarLivro(0);


        biblioteca.exibirLivrosDisponiveis();
        biblioteca.exibirLivrosEmprestados();


        biblioteca.devolverLivro(0);

       
        biblioteca.exibirLivrosDisponiveis();
        biblioteca.exibirLivrosEmprestados();
    }
}
