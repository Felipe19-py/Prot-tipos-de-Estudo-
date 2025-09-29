public class Biblioteca {
    private Livro[] livros;

    public Biblioteca(int tamanho) {
        livros = new Livro[tamanho];
    }

    public void adicionarLivro(int indice, Livro livro) {
        livros[indice] = livro;
    }

    public void emprestarLivro(int indice) {
        Livro livro = livros[indice];
        if (livro != null && !livro.isEmprestado()) {
            livro.setEmprestado(true);
            System.out.println("O livro \"" + livro.getTitulo() + "\" foi emprestado.");
        } else {
            System.out.println("Este livro não está disponível para empréstimo.");
        }
    }

    public void devolverLivro(int indice) {
        Livro livro = livros[indice];
        if (livro != null && livro.isEmprestado()) {
            livro.setEmprestado(false);
            System.out.println("O livro \"" + livro.getTitulo() + "\" foi devolvido.");
        } else {
            System.out.println("Este livro não está emprestado ou não existe.");
        }
    }

    public void exibirLivrosDisponiveis() {
        System.out.println("Livros disponíveis:");
        for (Livro livro : livros) {
            if (livro != null && !livro.isEmprestado()) {
                System.out.println(livro.getTitulo() + " - " + livro.getAutor());
            }
        }
    }

    public void exibirLivrosEmprestados() {
        System.out.println("Livros emprestados:");
        for (Livro livro : livros) {
            if (livro != null && livro.isEmprestado()) {
                System.out.println(livro.getTitulo() + " - " + livro.getAutor());
            }
        }
    }
}

